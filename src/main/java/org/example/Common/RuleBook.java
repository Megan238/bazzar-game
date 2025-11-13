package org.example.Common;

import org.example.Common.Action.Action;
import org.example.Referee.GameState;
import org.example.Referee.PlayerInfo;

import java.util.*;

// currently supports
//
// checking if a Random Pebble Or Exchange is valid
// checking if a sequence of Card purchase is valid
// check if the active player can buy a card
// check if the game is over given a turn state and players
// scoring of card points
// choosing random pebble from bank
public class RuleBook {

    // determines if the players Random Pebble request or sequence of exchanges is valid
    public static boolean checkRandomPebbleOrExchangeValid(TurnState turnState, List<Action> actions,
                                                           EquationTable equations) {
        return isValidRandomPebble(actions, turnState) || isValidExchange(turnState, actions, equations);
    }

    private static boolean isValidRandomPebble(List<Action> actions, TurnState turnState) {
        return actions.size() == 1 && actions.get(0).isRandomPebble() && turnState.getBankCopy().pebblesLeft() > 0;
    }

    // checks if a given sequence of Actions is a valid sequence of exchanges
    private static boolean isValidExchange(TurnState turnState, List<Action> actions, EquationTable equations) {
        List<UnidirectionalEquation> eqs = new ArrayList<>();
        for (Action action : actions) {
            if (!action.addIfUniEquation(eqs)) {
                return false;
            }
        }

        for (UnidirectionalEquation uniEq: eqs) {
            if (!equations.containsUnidirectional(uniEq)) {
                return false; // does the game equations contain this unidirectional equation?
            };
        }

        return new EquationTable(new ArrayList<>(eqs)).useEquationTable(turnState.showPlayerWallet(), turnState.getBankCopy());
    }

    // check if the list only contains card purchase actions and if they can buy the cards or not
    public static boolean checkCardPurchasesValid(TurnState turnState, List<Action> actions) {
        List<Card> cards = new ArrayList<>();
        for (Action a : actions) {
            if (!a.addIfCard(cards)) {
                return false;
            }
        }

        return canBuyCards(cards, turnState);
    }

    // Determines if active player can buy a list of cards
    public static boolean canBuyCards(List<Card> cardsToBuy, TurnState turnState) {
        PebbleCollection bank = turnState.getBankCopy();
        PebbleCollection wallet = turnState.showPlayerWallet();
        List<Card> visibleCards = turnState.getVisibleCardsCopy();
        for (Card c : cardsToBuy) {
            if (!c.buyCard(wallet, bank)) {
                return false;
            }
            if (!visibleCards.remove(c)) { // TODO: override equals + hashcode
                return false;
            }
        }

        return true;
    }

    // all players have been kicked at the end of a player’s turn
    // the bank is empty and no player can buy a card
    // a player has 20 points at the end of its turn;
    // no more cards are available for purchase
    public static boolean isGameOver(GameState gameState) {
        if (gameState.getPlayerInfoQueueCopy().isEmpty()) {
            return true;
        }
        TurnState currentTurnState = gameState.getTurnState();
        List<PlayerInfo> players = gameState.getPlayerInfoQueueCopy();
        return currentTurnState.getVisibleCardsCopy().isEmpty()
                || currentTurnState.activePlayer().getScore() >= GameConstants.MAX_POINTS ||
                (Collections.max(currentTurnState.getBankCopy().getPebblesMapCopy().values()) <= 0 &&
                noPlayerCanBuyCard(currentTurnState, players));
    }

    private static boolean noPlayerCanBuyCard(TurnState turnState, List<PlayerInfo> players) {
        for (PlayerInfo p : players) {
            for (Card c : turnState.getVisibleCardsCopy()) {
                    if (c.canBuyCard(p.getWalletCopy())) {
                        return false;
                    }
                }
        }
        return true;
    }

    // calculates the amount of points that would be yieled given the list of cards and wallet
    // assumption: this is a valid list of cards to purchase
    public static int calculateCardsPoint(PebbleCollection wallet, List<Card> cards) {
        int pebblesLeft = wallet.pebblesLeft();
        int points = 0;
        for (Card c : cards) {
            points += c.calculatePurchasePoints(pebblesLeft, GameConstants.SCORING_MATRIX);
            pebblesLeft -= c.getCardPebblesCopy().pebblesLeft();
        }
        return points;
    }

    // only gets called if bank has at least 1 pebble remaining and picks (not draw) a random/deterministic pebble
    public static PebbleCollection pickPebble(PebbleCollection bank) {
        if (bank.pebblesLeft() == 0) {
            return new PebbleCollection(); // return empty bank if no pebbles to give
        }
        if (GameConstants.deterministic) {
            return pickDeterministicPebble(bank);
        } else {
            return bank.getRandom();
        }
    }

    private static PebbleCollection pickDeterministicPebble(PebbleCollection bank) {

        Pebble[] pebbleColors = {Pebble.RED, Pebble.WHITE, Pebble.BLUE, Pebble.GREEN, Pebble.YELLOW};
        for (Pebble color : pebbleColors) {
            if (bank.getPebblesMapCopy().get(color) > 0) {
                Map<Pebble, Integer> map = new HashMap<>();

                map.put(color, 1);

                return new PebbleCollection(map);

            }

        }
        return new PebbleCollection(); // return empty bank if no pebbles to give
    }

    public static int calculateBonus(Bonus bonus, PlayerInfo playerInfo) {
        return switch (bonus) {
            case RWB -> pointsForRWBBonus(bonus, playerInfo);
            case SEY -> pointsForSEYBonus(bonus, playerInfo);
            default -> 0;
        };
    }

    private static int pointsForRWBBonus(Bonus bonus, PlayerInfo playerInfo) {
        PebbleCollection RWB = new PebbleCollection(0);
        RWB.putPebbleQuantity(Pebble.RED, 1);
        RWB.putPebbleQuantity(Pebble.WHITE, 1);
        RWB.putPebbleQuantity(Pebble.BLUE, 1);
        if (RWB.isSubset(playerInfo.getPebblesFromPurchasedCards())) {
            return GameConstants.RWB_BONUS_POINTS;
        }
        return 0;
    }

    private static int pointsForSEYBonus(Bonus bonus, PlayerInfo playerInfo) {
        PebbleCollection SEY = new PebbleCollection(1);
        if (SEY.isSubset(playerInfo.getPebblesFromPurchasedCards())) {
            return GameConstants.SEY_BONUS_POINTS;
        }
        return 0;
    }



}
