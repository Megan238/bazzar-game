package org.example.Player.Strategy;

import org.example.Common.*;
import org.example.Common.Action.Action;
import org.example.Referee.PlayerInfo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;


class MaxCardsStrategyTest {

    TurnState ts;
    TurnState emptyCard;
    TurnState smallWallet;
    TurnState largeWallet;
    org.example.Common.EquationTable EquationTable;
    EquationTable emptyEquationTable;
    List<Card> visibleCards;
    @BeforeEach
    void setUp() {
        Map<Pebble, Integer> oneRed = new HashMap<>();
        oneRed.put(Pebble.RED, 1);
        PebbleCollection oneRedCollection = new PebbleCollection(oneRed);
        Map<Pebble, Integer> threeRed = new HashMap<>();
        oneRed.put(Pebble.RED, 3);
        PebbleCollection threeRedCollection = new PebbleCollection(threeRed);
        Map<Pebble, Integer> oneBlueTwoWhite = new HashMap<>();
        oneBlueTwoWhite.put(Pebble.BLUE, 1);
        oneBlueTwoWhite.put(Pebble.WHITE, 2);
        PebbleCollection oneBlueTwoWhiteCollection = new PebbleCollection(oneBlueTwoWhite);
        Map<Pebble, Integer> threeWhite = new HashMap<>();
        threeWhite.put(Pebble.WHITE, 3);
        PebbleCollection threeWhiteCollection = new PebbleCollection(threeWhite);
        Map<Pebble, Integer> twoBlue = new HashMap<>();
        twoBlue.put(Pebble.BLUE, 2);
        PebbleCollection twoBlueCollection = new PebbleCollection(twoBlue);
        Map<Pebble, Integer> twoGreen = new HashMap<>();
        twoBlue.put(Pebble.GREEN, 2);
        PebbleCollection twoGreenCollection = new PebbleCollection(twoGreen);


        PebbleCollection bank = new PebbleCollection(20);

        Map<Pebble, Integer> RRBGG = new HashMap<>();
        RRBGG.put(Pebble.BLUE, 1);
        RRBGG.put(Pebble.RED, 2);
        RRBGG.put(Pebble.GREEN, 2);
        PebbleCollection RRBGGCollection = new PebbleCollection(RRBGG);

        Map<Pebble, Integer> fiveRed = new HashMap<>();
        fiveRed.put(Pebble.RED, 5);
        PebbleCollection fiveRedCollection = new PebbleCollection(fiveRed);

        Map<Pebble, Integer> WWGBB = new HashMap<>();
        WWGBB.put(Pebble.BLUE, 2);
        WWGBB.put(Pebble.GREEN, 1);
        WWGBB.put(Pebble.WHITE, 2);
        PebbleCollection WWGBBCollection = new PebbleCollection(WWGBB);

        Card fiveRedNoFace = new Card(fiveRedCollection, false);
        Card fiveRedFace = new Card(fiveRedCollection, true);
        Card WWGBBFace = new Card(WWGBBCollection, true); // starting 5 blue pebbles -> return 5 points
        Card RRBGGFace = new Card(RRBGGCollection, true);

        IEquation e1 = new BidirectionalEquation(threeRedCollection, twoBlueCollection);
        IEquation e2 = new BidirectionalEquation(oneBlueTwoWhiteCollection, oneRedCollection);
        IEquation e3 = new BidirectionalEquation(threeWhiteCollection, twoGreenCollection);
        IEquation e4 = new BidirectionalEquation(oneRedCollection, WWGBBCollection);

        List<IEquation> equations = Arrays.asList(e1,e2,e3,e4);
        emptyEquationTable = new EquationTable(new ArrayList<>());
        EquationTable = new EquationTable(equations);
        Map<Pebble, Integer> playerWallet = new HashMap<>();
        playerWallet.put(Pebble.RED, 6);
        playerWallet.put(Pebble.BLUE, 0);
        playerWallet.put(Pebble.GREEN, 0);
        playerWallet.put(Pebble.YELLOW, 0);
        playerWallet.put(Pebble.WHITE, 0);
        PebbleCollection playerWalletCollection = new PebbleCollection(playerWallet);

        PlayerInfo activePlayer = new PlayerInfo(playerWalletCollection, 0, "", new ArrayList<>());
        visibleCards = Arrays.asList(fiveRedNoFace, fiveRedFace, WWGBBFace, RRBGGFace);
        ts = new TurnState(bank, activePlayer, new ArrayList<>(), visibleCards);
        emptyCard  = new TurnState(bank, activePlayer, new ArrayList<>(), new ArrayList<>());
        smallWallet = new TurnState(bank, new PlayerInfo(new PebbleCollection(1), 0, "", new ArrayList<>()), new ArrayList<>(), visibleCards);
        largeWallet = new TurnState(bank, new PlayerInfo(new PebbleCollection(10), 0, "", new ArrayList<>()), new ArrayList<>(), visibleCards);

    }
    @Test
    void makeMove(){
        // no card can be bought with current pebble since
        // 1.no card available
        assertEquals(new MaxCardsStrategy().findBestCards(emptyCard).size(), 0);
        // 2.not enough pebble
        assertEquals(new MaxCardsStrategy().findBestCards(smallWallet).size(), 0);

    }

    @Test
    void makeMove2(){
        // one card can be bought after an exchange of pebbles
        IStrategy strategy = new MaxCardsStrategy();
        strategy.setEquations(EquationTable);
        List<Action> a1 = strategy.findBestExchanges(smallWallet);
        assertEquals(a1.size(), 1);
        List<UnidirectionalEquation> e1 = new ArrayList<>();
        for (Action a : a1) {
            a.addIfUniEquation(e1);
        }
        assertEquals(e1.size(), 1);
        PebbleCollection newW = smallWallet.showPlayerWallet();
        PebbleCollection newB = smallWallet.getBankCopy();
        for (UnidirectionalEquation e : e1) {
            e.useThisEquation(newW, newB);
        }
        TurnState newT =  new TurnState(newB, new PlayerInfo(newW, 0, "", new ArrayList<>()), new ArrayList<>(), visibleCards);
        assertEquals(new MaxCardsStrategy().findBestCards(newT).size(), 1);

        // two card can be bought after an exchange of pebbles
        List<Action> a2 =strategy.findBestExchanges(ts);
        assertEquals(a2.size(), 1);
        List<UnidirectionalEquation> e2 = new ArrayList<>();
        for (Action a : a2) {
            a.addIfUniEquation(e2);
        }
        assertEquals(e2.size(), 1);
        PebbleCollection newW2 = ts.showPlayerWallet();
        PebbleCollection newB2 = ts.getBankCopy();
        for (UnidirectionalEquation e : e2) {
            e.useThisEquation(newW2, newB2);
        }
        TurnState newT2 =  new TurnState(newB2, new PlayerInfo(newW2, 0,"",new ArrayList<>()), new ArrayList<>(), visibleCards);
        assertEquals(new MaxCardsStrategy().findBestCards(newT2).size(), 2);

    }






}