package org.example;

import org.example.Common.*;
import org.example.Common.PebbleCollection;
import org.example.Common.TurnState;
import org.example.Player.Player;
import org.example.Player.Strategy.MaxCardsStrategy;
import org.example.Referee.GameState;
import org.example.Referee.PlayerInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.example.Common.Action.Action;
import org.example.Common.Action.BuyCard;
import org.example.Common.Action.DoExchange;
import org.example.Common.Action.RandomPebble;

import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class RuleBookTest {

    // There are pebbles in bank
    @Test
    void validRandomPebble() {
        assertTrue(RuleBook.checkRandomPebbleOrExchangeValid(Example.emptyWalletFullBankOneCard(),
                List.of(new RandomPebble()), Example.oneEquationEquationTable()));
    }

    // Bank is empty
    @Test
    void invalidRandomPebble() {
        assertFalse(RuleBook.checkRandomPebbleOrExchangeValid(Example.emptyWalletEmptyBankOneCard(),
                List.of(new RandomPebble()), Example.oneEquationEquationTable()));
    }

    // Wallet and bank has enough pebbles and exchange is on equation table
    @Test
    void validExchanges() {
        assertTrue(RuleBook.checkRandomPebbleOrExchangeValid(Example.fullWalletFullBankOneCard(),
                List.of(new DoExchange(Example.oneRedToOneBlueUnidirectionalEquation())),
                Example.oneEquationEquationTable()));
    }

    // Bank is empty
    @Test
    void invalidExchanges() {
        assertFalse(RuleBook.checkRandomPebbleOrExchangeValid(Example.fullWalletEmptyBankOneCard(),
                List.of(new DoExchange(Example.oneRedToOneBlueUnidirectionalEquation())),
                Example.oneEquationEquationTable()));
    }

    // Exchange doesn't exist on equation table
    @Test
    void invalidExchangesDoesntExist() {
        assertFalse(RuleBook.checkRandomPebbleOrExchangeValid(Example.fullWalletFullBankOneCard(),
                List.of(new DoExchange(Example.oneRedOneWhiteToOneYellowUnidirectionalEquation())),
                Example.oneEquationEquationTable()));
    }

    // Player has enough pebbles and card exists in visible cards
    @Test
    void validCardPurchases() {
        assertTrue(RuleBook.checkCardPurchasesValid(Example.fullWalletEmptyBankOneCard(),
                List.of(new BuyCard(Example.fiveRedWithFaceCard()))));
    }

    // Player doesn't have enough pebbles
    @Test
    void invalidCardPurchases() {
        assertFalse(RuleBook.checkCardPurchasesValid(Example.emptyWalletEmptyBankOneCard(),
                List.of(new BuyCard(Example.fiveRedWithFaceCard()))));
    }

    // Card doesn't exist in visible cards
    @Test
    void invalidCardPurchasesDoesntExist() {
        assertFalse(RuleBook.checkCardPurchasesValid(Example.emptyWalletEmptyBankOneCard(),
                List.of(new BuyCard(Example.oneOfEachWithoutFaceCard()))));
    }

    // Player has enough pebbles and cards exist in visible cards
    @Test
    void canBuyCards() {
        assertTrue(RuleBook.canBuyCards(List.of(Example.fiveRedWithFaceCard(), Example.oneOfEachWithoutFaceCard()),
                Example.fullWalletFullBankTwoCards()));
    }

    // Player doesn't have enough pebbles
    @Test
    void cantBuyCards() {
        assertFalse(RuleBook.canBuyCards(List.of(Example.fiveRedWithFaceCard(), Example.oneOfEachWithoutFaceCard()),
                Example.emptyWalletFullBankOneCard()));
    }

    // Second card doesn't exist in visible cards
    @Test
    void cantBuyCardsDoesntExist() {
        assertFalse(RuleBook.canBuyCards(List.of(Example.fiveRedWithFaceCard(), Example.oneOfEachWithoutFaceCard()),
                Example.fullWalletFullBankOneCard()));
    }

    // No more players in game state
    @Test
    void gameOverNoMorePlayers() {
        assertTrue(RuleBook.isGameOver(Example.noPlayersGameState()));
    }

    // Bank is empty and no player can buy a card
    @Test
    void gameOverBankIsEmptyAndCantPurchase() {
        assertTrue(RuleBook.isGameOver(Example.emptyBankGameState()));
    }

    // Player has at least 20 points at end of turn
    @Test
    void gameOverWinner() {
        assertTrue(RuleBook.isGameOver(Example.winnerGameState()));
    }

    // No more visible cards
    @Test
    void gameOverNoMoreVisibleCards() {
        assertTrue(RuleBook.isGameOver(Example.noCardsGameState()));
    }

    // Wallet starts with 10 pebbles
    // List of cards contains a card with face and card with no face
    // 2 + 5
    @Test
    void calculateCardsPoint() {
        PebbleCollection twoOfEachWallet = Example.twoOfEachPebbleCollection();
        List<Card> cards = Example.twoVisiblesNoInvisibleCardCollection().getVisibleCards();
        assertEquals(GameConstants.SCORING_MATRIX[3][1] + GameConstants.SCORING_MATRIX[0][0],
                RuleBook.calculateCardsPoint(twoOfEachWallet, cards));
    }

    @Test
    void pickPebble() {
        PebbleCollection oneOfEach = Example.oneOfEachPebbleCollection();

        PebbleCollection pick = RuleBook.pickPebble(oneOfEach);
        assertEquals(1, pick.getPebbleCount(Pebble.RED));
        oneOfEach.removePebbles(pick);

        pick = RuleBook.pickPebble(oneOfEach);
        assertEquals(1, pick.getPebbleCount(Pebble.WHITE));
        oneOfEach.removePebbles(pick);

        pick = RuleBook.pickPebble(oneOfEach);
        assertEquals(1, pick.getPebbleCount(Pebble.BLUE));
        oneOfEach.removePebbles(pick);

        pick = RuleBook.pickPebble(oneOfEach);
        assertEquals(1, pick.getPebbleCount(Pebble.GREEN));
        oneOfEach.removePebbles(pick);

        pick = RuleBook.pickPebble(oneOfEach);
        assertEquals(1, pick.getPebbleCount(Pebble.YELLOW));
        oneOfEach.removePebbles(pick);
    }
}