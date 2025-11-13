package org.example.Player.Strategy;

import org.example.Common.*;
import org.example.Common.Action.Action;
import org.example.Common.Action.BuyCard;
import org.example.Referee.PlayerInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

class MaxPointsStrategyTest {
    private IStrategy strategy;
    private Card fourBlueFace;
    private PebbleCollection bank;
    private PebbleCollection oneRedCollection;
    private PebbleCollection twoBlueCollection;
    private PebbleCollection fiveBlueCollection;
    private PebbleCollection fourBlueCollection;
    private PebbleCollection oneBlueCollection;

    @BeforeEach
    void setUp() {
        Map<Pebble, Integer> oneRed = new HashMap<>();
        oneRed.put(Pebble.RED, 1);
        oneRedCollection = new PebbleCollection(oneRed);

        Map<Pebble, Integer> twoBlue = new HashMap<>();
        twoBlue.put(Pebble.BLUE, 2);
        twoBlueCollection = new PebbleCollection(twoBlue);

        Map<Pebble, Integer> oneBlue = new HashMap<>();
        oneBlue.put(Pebble.BLUE, 1);
        oneBlueCollection = new PebbleCollection(oneBlue);

        Map<Pebble, Integer> fiveBlue = new HashMap<>();
        fiveBlue.put(Pebble.BLUE, 5);
        fiveBlueCollection = new PebbleCollection(fiveBlue);

        Map<Pebble, Integer> fourBlue = new HashMap<>();
        fourBlue.put(Pebble.BLUE, 4);
        fourBlueCollection = new PebbleCollection(fourBlue);

        this.bank = new PebbleCollection(100);
    }



    @Test
    void makeMove() {
        Card fiveBlueNoFace = new Card(fiveBlueCollection, false); // starting 5 blue pebbles -> return 5 points
        this.fourBlueFace = new Card(fourBlueCollection, true); // starting 5 blue pebbles -> return 5 points

        Card oneBlueNoFace = new Card(oneBlueCollection, false);
        IEquation oneRedToBlue = new BidirectionalEquation(oneRedCollection, twoBlueCollection);
        List<IEquation> equations = Arrays.asList(oneRedToBlue);
        EquationTable emptyEquationTable = new EquationTable(new ArrayList<>());

        Map<Pebble, Integer> playerWallet = new HashMap<>();
        playerWallet.put(Pebble.BLUE, 5);
        PebbleCollection playerWalletCollection = new PebbleCollection(playerWallet);

        PlayerInfo activePlayer = new PlayerInfo(playerWalletCollection, 0, "", new ArrayList<>());
        List<Card> visibleCards = Arrays.asList(fiveBlueNoFace, fourBlueFace);
        TurnState ts = new TurnState(bank, activePlayer, new ArrayList<>(), visibleCards);

//        this.strategy = new MaxPointsStrategy(ts, emptyEquationTable);
        // testing card tie-break of cards,
//        List<Action> res = this.strategy.makeMove();
        Action buyCard = new BuyCard(fourBlueFace);
//        assertEquals(Arrays.asList(buyCard), res);
    }

    @Test
    void makeMove2() {
        // test smallest wallet
        Map<Pebble, Integer> oneRedTwoBlue = new HashMap<>();
        oneRedTwoBlue.put(Pebble.RED, 1);
        oneRedTwoBlue.put(Pebble.BLUE, 2);
        PebbleCollection oneRedTwoBlueCollection = new PebbleCollection(oneRedTwoBlue);

        Map<Pebble, Integer> twoRedOneBlue = new HashMap<>();
        twoRedOneBlue.put(Pebble.RED, 2);
        twoRedOneBlue.put(Pebble.BLUE, 1);
        PebbleCollection twoRedOneBlueCollection = new PebbleCollection(twoRedOneBlue);

        Card oneRedTwoBlueNoFace = new Card(oneRedTwoBlueCollection, false);
        Card twoRedOneBlueNoFace = new Card(twoRedOneBlueCollection, false);

        List<Card> visible = Arrays.asList(oneRedTwoBlueNoFace, twoRedOneBlueNoFace);

        Map<Pebble, Integer> playerWallet1Map = new HashMap<>();
        playerWallet1Map.put(Pebble.RED, 2);
        playerWallet1Map.put(Pebble.BLUE, 2);
        PebbleCollection playerWallet1 = new PebbleCollection(playerWallet1Map);
        PlayerInfo activePlayer = new PlayerInfo(playerWallet1, 0, "", new ArrayList<>());
        TurnState ts = new TurnState(this.bank, activePlayer, new ArrayList<>(), visible);
//        IStrategy s = new MaxPointsStrategy(ts, new EquationTable(new ArrayList<>()));

        // B < R
        List<Action> result = new ArrayList<>();
        result.add(new BuyCard(twoRedOneBlueNoFace));
//        assertEquals(result, s.makeMove());
    }

    @Test
    void testEquationsTiebreak() {
        Map<Pebble, Integer> oneRed = new HashMap<>();
        oneRed.put(Pebble.RED, 1);
        PebbleCollection oneRedCollection = new PebbleCollection(oneRed);

        Map<Pebble, Integer> oneYellow = new HashMap<>();
        oneYellow.put(Pebble.YELLOW, 1);
        PebbleCollection oneYellowCollection = new PebbleCollection(oneYellow);

        IEquation oneRedToYellow = new BidirectionalEquation(oneRedCollection, oneYellowCollection);
        IEquation oneYellowToRed = new BidirectionalEquation(oneYellowCollection, oneRedCollection);
        List<IEquation> equations = Arrays.asList(oneRedToYellow, oneYellowToRed);

        Card oneRedCard = new Card(oneRedCollection, false);
        List<Card> oneCard = Arrays.asList(oneRedCard);


        PlayerInfo pi = new PlayerInfo(oneRedCollection, 0, "", new ArrayList<>());
        TurnState ts = new TurnState(this.bank, pi, new ArrayList<>(), oneCard);
//        IStrategy strat = new MaxPointsStrategy(ts, new EquationTable(new ArrayList<>()));
        List<Action> act = Arrays.asList(new BuyCard(oneRedCard));
        // 1 red -> 1 yellow
        // 1 yellow -> 1 red

        // shortest amount of trades
//        assertEquals(act, strat.makeMove());
    }
}