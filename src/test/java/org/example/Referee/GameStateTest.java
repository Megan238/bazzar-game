package org.example.Referee;

import org.example.Common.Action.BuyCard;
import org.example.Common.Action.DoExchange;
import org.example.Common.Action.RandomPebble;
import org.example.Common.*;
import org.example.Example;
import org.example.Player.Player;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class GameStateTest {

    // all players have been kicked at the end of a player’s turn
    @Test
    void isGameOver() {
        GameState gs = Example.haveExceptionGameState();
        gs.banPlayer();
        gs.banPlayer();
        gs.banPlayer();
        gs.handleRequestPebbleOrTrades(new ArrayList<>());
        assertTrue(gs.isGameOver());
    }

    // the bank is empty and no player can buy a card
    @Test
    void isGameOver2() {
        assertTrue(Example.noActionGameState().isGameOver());
    }

    // a player has 20 points at the end of its turn;
    @Test
    void isGameOver3() {
        PebbleCollection bank = new PebbleCollection(3);
        GameState gs = new GameState(bank, Example.fourVisiblesOneInvisibleCardCollection(),
                new ArrayDeque<>(Example.threeContainWinPlayerInfos()), Example.threeNormalPlayers());
        assertTrue(gs.isGameOver());
    }

    // no more cards are available for purchase
    @Test
    void isGameOver4() {
        CardCollection cc = new CardCollection(new ArrayList<>(), new ArrayList<>());
        GameState gs = new GameState(new PebbleCollection(2),
                cc, new LinkedList<>(Example.threeLotsPebblesPlayerInfos()), Example.threeNormalPlayers());
        assertTrue(gs.isGameOver());
    }

    @Test
    void result() {
        // tested in referee
    }

    @Test
    void handleRequestPebbleOrTrades() {
        // do a exchange
        GameState gs = Example.canBuyCardGameState();
        gs.setup(Example.threeEquationsEquationTable());
        assertEquals(gs.getPlayerInfoQueueCopy().size(), 3);
        assertEquals(gs.getPlayerInfoQueueCopy().get(0).getWalletCopy().getPebbleCount(Pebble.BLUE), 5);
        assertEquals(gs.getPlayerInfoQueueCopy().get(0).getWalletCopy().getPebbleCount(Pebble.RED), 5);
        assertEquals(gs.getCards().getInvisibleCards().size(), 1);
        gs.handleRequestPebbleOrTrades(
                new ArrayList<>(List.of(new DoExchange(Example.OneBlueToOneRedUnidirectionalEquation()))));
        assertEquals(gs.getPlayerInfoQueueCopy().size(), 3);
        assertEquals(gs.getPlayerInfoQueueCopy().get(0).getWalletCopy().getPebbleCount(Pebble.BLUE), 4);
        assertEquals(gs.getPlayerInfoQueueCopy().get(0).getWalletCopy().getPebbleCount(Pebble.RED), 6);
        assertEquals(gs.getCards().getInvisibleCards().size(), 0);

        // do random pebble
        gs.handleRequestPebbleOrTrades(
                new ArrayList<>(List.of(new RandomPebble())));
        assertEquals(gs.getPlayerInfoQueueCopy().get(0).getWalletCopy().getPebbleCount(Pebble.RED), 7);

    }

    @Test
    void handleRequestCards() {
        GameState gs = Example.canBuyCardGameState();
        gs.setup(Example.threeEquationsEquationTable());
        assertEquals(gs.getCards().getVisibleCards().size(), 4);
        gs.handleRequestCards(new ArrayList<>(List.of(new BuyCard(Example.fiveRedWithoutFaceCard()))));
        assertEquals(gs.getCards().getVisibleCards().size(), 3);

    }


    @Test
    void getTurnState() {
        GameState gs = Example.canBuyCardGameState();
        TurnState ts = gs.getTurnState();
        assertEquals(ts.getBankCopy(), gs.getBankCopy());
        assertEquals(ts.getVisibleCardsCopy(), gs.getCards().getVisibleCards());
        for (int i = 1; i < ts.getRemainingPlayerScoresCopy().size(); i++) {
            assertEquals(gs.getPlayerInfoQueueCopy().get(i).getScore(), ts.getRemainingPlayerScoresCopy().get(i-1));
        }
    }

    @Test
    void handleBonus() {
        GameState gs = Example.canBuyCardGameState();
        // no player has bought a card, so score stay unchanged after bonus
        ArrayList<Integer> score = new ArrayList<>();
        for (PlayerInfo p : gs.getPlayerInfoQueueCopy()) {
            score.add(p.getScore());
        }
        gs.handleBonus(Bonus.NONE);
        for (int i = 0; i < score.size(); i++) {
            assertEquals(score.get(i), gs.getPlayerInfoQueueCopy().get(i).getScore());
        }
    }

    @Test
    void handleBonus2() {
        // one player satisfy the bonus for SEY while the two others don't
        GameState gs2 = Example.bonusGameState();
        ArrayList<Integer> score2 = new ArrayList<>();
        for (PlayerInfo p : gs2.getPlayerInfoQueueCopy()) {
            score2.add(p.getScore());
        }
        gs2.handleBonus(Bonus.SEY);
        assertEquals(score2.get(0), gs2.getPlayerInfoQueueCopy().get(0).getScore());
        assertEquals(score2.get(1) + GameConstants.SEY_BONUS_POINTS, gs2.getPlayerInfoQueueCopy().get(1).getScore());
        assertEquals(score2.get(2), gs2.getPlayerInfoQueueCopy().get(2).getScore());
    }

    @Test
    void handleBonus3() {
        // two player satisfy the bonus for RWB while one doesn't
        GameState gs3 = Example.bonusGameState();
        ArrayList<Integer> score3 = new ArrayList<>();
        for (PlayerInfo p : gs3.getPlayerInfoQueueCopy()) {
            score3.add(p.getScore());
        }
        gs3.handleBonus(Bonus.RWB);
        assertEquals(score3.get(0) + GameConstants.RWB_BONUS_POINTS , gs3.getPlayerInfoQueueCopy().get(0).getScore());
        assertEquals(score3.get(1) + GameConstants.RWB_BONUS_POINTS , gs3.getPlayerInfoQueueCopy().get(1).getScore());
        assertEquals(score3.get(2) , gs3.getPlayerInfoQueueCopy().get(2).getScore());
    }


}