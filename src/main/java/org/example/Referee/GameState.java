package org.example.Referee;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import org.example.Common.Action.Action;
import org.example.Common.*;
import org.example.Common.RuleBook;

import java.util.*;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class GameState {
    private final PebbleCollection bank;
    private final CardCollection cards;
    private final Queue<PlayerInfo> playerInfoQueue; // always contains reachable players
    private final Map<PlayerInfo, IPlayer> mapPlayer;

    public GameState(List<IPlayer> players) {
        this.cards = new CardCollection();
        this.bank = new PebbleCollection(GameConstants.INITIAL_PEBBLE_COUNT_FOR_EACH_COLOR);
        this.playerInfoQueue = new LinkedList<>();
        this.mapPlayer = new HashMap<>();
        for (IPlayer player : players) {
            PlayerInfo info = new PlayerInfo(player.name());
            this.playerInfoQueue.add(info);
            mapPlayer.put(info, player);
        }
    }

    public GameState(PebbleCollection bank, CardCollection cards, Queue<PlayerInfo> pi, List<IPlayer> players) {
        this.bank = bank.getCopy();
        this.cards = cards.getCopy();
        this.playerInfoQueue = new LinkedList<>();
        this.mapPlayer = new HashMap<>();
        List<PlayerInfo> tempPlayerInfo = new ArrayList<>(pi);
        assert (pi.size() == players.size());
        for (int i = 0; i < tempPlayerInfo.size(); i += 1) {
            PlayerInfo currentPlayerInfo = tempPlayerInfo.get(i);
            this.playerInfoQueue.add(currentPlayerInfo);
            mapPlayer.put(currentPlayerInfo, players.get(i));
        }
    }

    public GameState getCopy() {
        Queue<PlayerInfo> piCopy = new ArrayDeque<>();
        for (PlayerInfo playerInfo : this.playerInfoQueue) {
            piCopy.add(playerInfo.getCopy());
        }
        return new GameState(this.bank.getCopy(), this.cards.getCopy(), piCopy,
                new ArrayList<>(this.mapPlayer.values()));
    }

    public void banPlayer() {
        this.playerInfoQueue.remove();
    }

    // for view only
    public CardCollection getCards() {
        return this.cards;
    }

    public void handleRequestPebbleOrTrades(List<Action> actions) {
        if (!actions.isEmpty() && actions.get(0).isRandomPebble()) {
            PebbleCollection p = RuleBook.pickPebble(this.bank.getCopy());
            this.bank.removePebbles(p);
            this.playerInfoQueue.peek().addPebblesToWallet(p);
        } else {
            List<UnidirectionalEquation> eqs = new LinkedList<>();
            for (Action a : actions) {
                a.addIfUniEquation(eqs);
            }
            for (UnidirectionalEquation e : eqs) {
                this.playerInfoQueue.peek().useEquation(e, this.bank);
            }
            this.removeInvisibleCard();
        }
    }


    private void removeInvisibleCard() {
        cards.removeLastCard();
    }


    public void handleRequestCards(List<Action> actions) {
        List<Card> cardsToBuy = new ArrayList<>();
        for (Action a : actions) {
            a.addIfCard(cardsToBuy);
        }
        int pts = RuleBook.calculateCardsPoint(this.playerInfoQueue.peek().getWalletCopy(), cardsToBuy);
        for (Card c : cardsToBuy) {
            this.playerInfoQueue.peek().buyCard(c, cards, this.bank);
        }
        this.playerInfoQueue.peek().incrementScore(pts);
    }


    public PebbleCollection getBankCopy() {
        return new PebbleCollection(this.bank.getPebblesMapCopy());
    }

    public List<PlayerInfo> getPlayerInfoQueueCopy() {
        return this.playerInfoQueue.stream().map(PlayerInfo::getCopy).toList();
    }

    public TurnState getTurnState() {
        List<Integer> playerScores = new ArrayList<>();
        List<PlayerInfo> playerInfoList = this.getPlayerInfoQueueCopy();

        for (int i = 1; i < playerInfoList.size(); i += 1) { // skipping current player
            playerScores.add(playerInfoList.get(i).getScore());
        }
        return new TurnState(this.bank, playerInfoList.get(0),
                playerScores, this.cards.getVisibleCards());
    }

    public void addPebblesToBank(PebbleCollection pebbles) {
        this.bank.addPebbles(pebbles);
    }

    public void removePebblesFromBank(PebbleCollection pebbles) {
        this.bank.removePebbles(pebbles);
    }

    public void nextTurn() {
        this.cards.reloadCards();
        PlayerInfo p = playerInfoQueue.remove();
        this.playerInfoQueue.add(p);
    }

    public IPlayer getActivePlayer() {
        return this.mapPlayer.get(this.playerInfoQueue.peek());
    }

    public boolean isGameOver() {
        return RuleBook.isGameOver(this);
    }

    // should only be called when game is over
    // first list is winner
    // second list is the misbehaved player
    public List<List<String>> result() {
        List<String> winner = new ArrayList<>();
        List<String> misbehaved = new ArrayList<>();
        int currentMax = -1;
        for (PlayerInfo p : this.mapPlayer.keySet()) {
            if (!this.playerInfoQueue.contains(p)) {
                misbehaved.add(this.mapPlayer.get(p).name());
            } else if (p.getScore() > currentMax) {
                winner = new ArrayList<>();
                winner.add(this.mapPlayer.get(p).name());
                currentMax = p.getScore();
            } else if (p.getScore() == currentMax) {
                winner.add(this.mapPlayer.get(p).name());
            }
        }
        List<List<String>> result = Arrays.asList(winner, misbehaved);
        this.informResult(result);

        return result;
    }

    private void informResult(List<List<String>> result) {
        List<String> winner = result.get(0);
        List<String> misbehaved = result.get(1);
        for (PlayerInfo player : this.mapPlayer.keySet()) {
            IPlayer p = this.mapPlayer.get(player);
            ListeningExecutorService executor = MoreExecutors.listeningDecorator(Executors.newSingleThreadExecutor());
            ListenableFuture<Void> future = executor.submit(() -> {
                p.win(winner.contains(p.name()));
                return null;
            });
            try {
                if (!misbehaved.contains(p.name())) {
                    future.get(GameConstants.PLAYER_MOVE_TIMEOUT_IN_SECONDS, TimeUnit.SECONDS);
                }
            } catch (Exception e) {
                winner.remove(p.name());
                misbehaved.add(p.name());
                this.playerInfoQueue.remove(player);
            }
        }
        Collections.sort(winner);
        Collections.sort(misbehaved);
    }



    public boolean setup(EquationTable equations) {
        for (PlayerInfo pi : this.mapPlayer.keySet()) {
            ListeningExecutorService executor = MoreExecutors.listeningDecorator(Executors.newSingleThreadExecutor());
            ListenableFuture<Void> future = executor.submit(() -> {
                this.mapPlayer.get(pi).setup(equations);
                return null;
            });
            try {
                future.get(GameConstants.PLAYER_MOVE_TIMEOUT_IN_SECONDS, TimeUnit.SECONDS);
            } catch (Exception e) {
                this.playerInfoQueue.remove(pi);
            }
        }

        return playerInfoQueue.size() <= 6 && !playerInfoQueue.isEmpty();
    }

    public void handleBonus(Bonus bonus) {
        for (PlayerInfo pi : this.playerInfoQueue) {
            int points = RuleBook.calculateBonus(bonus, pi);
            pi.incrementScore(points);
        }
    }

    public JsonElement toJson() {
        JsonObject node = new JsonObject();
        // Assuming `bank.toJson()` and `cards.toJson(boolean)` return JsonElements with Gson
        node.add("bank", bank.toJson());
        node.add("visibles", cards.toJson(true));
        node.add("cards", cards.toJson(false));
        // Create a JsonArray for players
        JsonArray players = new JsonArray();
        for (PlayerInfo playerInfo : this.playerInfoQueue) {
            players.add(playerInfo.toJson());
        }
        node.add("players", players);

        return node;
    }

}
