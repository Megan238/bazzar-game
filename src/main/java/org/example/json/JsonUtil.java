package org.example.json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import org.example.Player.*;
import org.example.Common.*;
import org.example.Player.Strategy.IStrategy;
import org.example.Player.Strategy.MaxCardsStrategy;
import org.example.Player.Strategy.MaxPointsStrategy;
import org.example.Referee.GameState;
import org.example.Referee.PlayerInfo;

import java.util.*;
public class JsonUtil {


    public static List<UnidirectionalEquation> toUnidirectionalEquation(List<List<List<String>>> rulesString) {
        List<UnidirectionalEquation> rules = new LinkedList<>();
        for (List<List<String>> rule : rulesString) {
            PebbleCollection left = constructPebbleCollection(rule.get(0).toArray(new String[0]));
            PebbleCollection right = constructPebbleCollection(rule.get(1).toArray(new String[0]));
            UnidirectionalEquation uni = new UnidirectionalEquation(left, right);
            rules.add(uni);
        }
        return rules;
    }
    public static List<IEquation> toBidirectionalEquation(List<List<List<String>>> rulesString) {
        List<IEquation> rules = new LinkedList<>();
        for (List<List<String>> rule : rulesString) {
            PebbleCollection left = constructPebbleCollection(rule.get(0).toArray(new String[0]));
            PebbleCollection right = constructPebbleCollection(rule.get(1).toArray(new String[0]));
            BidirectionalEquation bi = new BidirectionalEquation(left, right);
            rules.add(bi);
        }
        return rules;
    }

    public static TurnState toTurnState(TurnStateJson turn) {
        PebbleCollection wallet = constructPebbleCollection(turn.active().wallet());
        PlayerInfo active = new PlayerInfo(wallet, turn.active().score(), "", new ArrayList<>());
        List<Card> cards = new LinkedList<>();
        for (CardJson c : turn.cards()) {
            cards.add(new Card(constructPebbleCollection(c.pebbles), c.isFace()));
        }
        return new TurnState(constructPebbleCollection(turn.bank()),
                active, Arrays.stream(turn.scores()).boxed().toList(), cards);
    }


    public static PebbleCollection constructPebbleCollection(String[] pebbles) {
        Map<Pebble, Integer> res = new HashMap<>();
        for (String color : pebbles) {
            Pebble p = Pebble.valueOf(color.toUpperCase());
            res.put(p, res.getOrDefault(p, 0) + 1);
        }

        return new PebbleCollection(res);
    }

    private static CardCollection constructCardCollection(GameStateJson gsj) {
        // cards
        List<Card> visible = new ArrayList<>();
        List<Card> invisible = new ArrayList<>();
        for (CardJson cj : gsj.visibles()) {
            PebbleCollection collection = constructPebbleCollection(cj.pebbles);
            boolean hasSmiley = cj.isFace();
            Card c = new Card(collection, hasSmiley);
            visible.add(c);
        }

        for (CardJson cj : gsj.cards()) {
            PebbleCollection collection = constructPebbleCollection(cj.pebbles);
            boolean hasSmiley = cj.isFace();
            Card c = new Card(collection, hasSmiley);
            invisible.add(c);
        }

        return new CardCollection(visible, invisible);
    }

    public static List<Card> toListCard(List<CardJson> cards) {
        List<Card> cardList = new LinkedList<>();
        for (CardJson cj : cards) {
            PebbleCollection collection = constructPebbleCollection(cj.pebbles);
            boolean hasSmiley = cj.isFace();
            Card c = new Card(collection, hasSmiley);
            cardList.add(c);
        }
        return cardList;
    }

    private static List<PlayerInfo> constructPlayerInfos(PlayerJson[] players, String[] name) {
        List<PlayerInfo> playerInfos = new ArrayList<>();
        for (int i = 0; i < players.length; i++) {
            PebbleCollection pc = constructPebbleCollection(players[i].wallet());
            PlayerInfo pi = new PlayerInfo(pc, players[i].score(), name[i], toListCard(Arrays.stream(players[i].cards()).toList()));
            playerInfos.add(pi);
        }

        return playerInfos;
    }

    public static List<IPlayer> actorsToIPlayers(JsonArray actors) {
        List<IPlayer> players = new ArrayList<>();
        for (JsonElement actor : actors) {
            players.add(convertActorToPlayer(actor.getAsJsonArray()));
        }
        return players;
    }

    private static IPlayer convertActorToPlayer(JsonArray actor) {
        int NAME_INDEX = 0;
        int EXCEPTION_INDEX = 2;
        int CHEAT_INDEX = 3;
        String name = actor.get(NAME_INDEX).getAsString();
        IStrategy strategy = convertActorToStrategy(actor);
        return switch (actor.size()) {
            case 2 -> new Player(strategy, name);
            case 3 -> new ExceptionPlayer(strategy, name, MethodName.fromString(actor.get(EXCEPTION_INDEX).getAsString()));
            case 4 -> {
                if (actor.get(EXCEPTION_INDEX).getAsString().equals("a cheat")) {
                    Cheat cheat = Cheat.fromString(actor.get(CHEAT_INDEX).getAsString());
                    yield new CheatPlayer(strategy, name, cheat);
                } else {
                    MethodName methodName = MethodName.fromString(actor.get(EXCEPTION_INDEX).getAsString());
                    int count = Integer.parseInt(actor.get(CHEAT_INDEX).getAsString());
                    yield new LoopPlayer(strategy, name, methodName, count);
                }
            }
            default -> throw new IllegalArgumentException("Unknown actor JSON.");
        };
    }

    private static IStrategy convertActorToStrategy(JsonArray actor) {
        int POLICY_INDEX = 1;
        Policy policy = Policy.fromString(actor.get(POLICY_INDEX).getAsString());
        return switch(policy) {
            case PURCHASE_POINTS -> new MaxPointsStrategy();
            case PURCHASE_SIZE -> new MaxCardsStrategy();
        };
    }

    public static GameState toGameState(GameStateJson gsj, List<IPlayer> players) {
        PebbleCollection bankPebbleCollection = constructPebbleCollection(gsj.bank());
        CardCollection cc = constructCardCollection(gsj);
        if (players.size() != gsj.players().length) {
            throw new IllegalArgumentException("JSON player lists must be of same size.");
        }
        String[] names = new String[players.size()];
        int i = 0;
        for (IPlayer player : players) {
            names[i] = player.name();
            i++;
        }
        List<PlayerInfo> playerInfos = constructPlayerInfos(gsj.players(), names);
        return new GameState(bankPebbleCollection, cc, new LinkedList<>(playerInfos), players);
    }

    public static GameState toGameStateWithoutActor(GameStateJson gsj) {
        List<IPlayer> players = new ArrayList<>();
        for (int i = 0; i< gsj.players().length; i++) {
            players.add(new Player(new MaxCardsStrategy(), "random"));
        }
        return toGameState(gsj, players);
    }

}
