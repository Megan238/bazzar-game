package org.example;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import org.example.Common.*;
import org.example.Player.Cheat;
import org.example.Player.CheatPlayer;
import org.example.Player.ExceptionPlayer;
import org.example.Player.Player;
import org.example.Player.Strategy.MaxCardsStrategy;
import org.example.Player.Strategy.MaxPointsStrategy;
import org.example.Referee.GameState;
import org.example.Referee.PlayerInfo;

import java.util.*;

public class Example {

    public static PebbleCollection oneRedPebbleCollection() {
        return customPebbleCollection(1, 0, 0, 0, 0);
    }

    public static PebbleCollection oneBluePebbleCollection() {
        return customPebbleCollection(0, 0, 1, 0, 0);
    }

    public static PebbleCollection oneYellowPebbleCollection() {
        return customPebbleCollection(0, 0, 0, 0, 1);
    }

    public static PebbleCollection oneRedOneWhitePebbleCollection() {
        return customPebbleCollection(1, 1, 0, 0, 0);
    }

    public static PebbleCollection oneWhiteOneGreenPebbleCollection() {
        return customPebbleCollection(0, 1, 0, 1, 0);
    }

    public static PebbleCollection twoRedTwoYellowPebbleCollection() {
        return customPebbleCollection(2, 0, 0, 0, 2);
    }

    public static PebbleCollection fiveRedPebbleCollection() {
        return customPebbleCollection(5, 0, 0, 0, 0);
    }

    public static PebbleCollection RRRWBPebbleCollection() {
        return customPebbleCollection(3, 1, 1, 0, 0);
    }

    public static PebbleCollection twoRedThreeBluePebbleCollection() { return customPebbleCollection(2, 0, 3, 0, 0); }

    public static PebbleCollection oneOfEachPebbleCollection() {
        return customPebbleCollection(1, 1, 1, 1, 1);
    }

    public static PebbleCollection twoOfEachPebbleCollection() {
        return customPebbleCollection(2, 2, 2, 2, 2);
    }

    private static PebbleCollection customPebbleCollection(int red, int white, int blue, int green, int yellow) {
        Map<Pebble, Integer> initial = new HashMap<>();
        initial.put(Pebble.RED, red);
        initial.put(Pebble.WHITE, white);
        initial.put(Pebble.BLUE, blue);
        initial.put(Pebble.GREEN, green);
        initial.put(Pebble.YELLOW, yellow);
        return new PebbleCollection(initial);
    }

    public static BidirectionalEquation oneRedAndOneBlueBidirectionalEquation() {
        return new BidirectionalEquation(oneRedPebbleCollection(), oneBluePebbleCollection());
    }

    public static BidirectionalEquation oneRedOneWhiteAndOneYellowBidirectionalEquation() {
        return new BidirectionalEquation(oneRedOneWhitePebbleCollection(), oneYellowPebbleCollection());
    }

    public static BidirectionalEquation oneWhiteOneGreenAndTwoRedTwoYellowBidirectionalEquation() {
        return new BidirectionalEquation(oneWhiteOneGreenPebbleCollection(), twoRedTwoYellowPebbleCollection());
    }

    public static UnidirectionalEquation oneRedToOneBlueUnidirectionalEquation() {
        return new UnidirectionalEquation(oneRedPebbleCollection(), oneBluePebbleCollection());
    }

    public static UnidirectionalEquation oneRedOneWhiteToOneYellowUnidirectionalEquation() {
        return new UnidirectionalEquation(oneRedOneWhitePebbleCollection(), oneYellowPebbleCollection());
    }

    public static UnidirectionalEquation oneWhiteOneGreenToTwoRedTwoYellowUnidirectionalEquation() {
        return new UnidirectionalEquation(oneWhiteOneGreenPebbleCollection(), twoRedTwoYellowPebbleCollection());
    }

    public static UnidirectionalEquation OneBlueToOneRedUnidirectionalEquation() {
        return new UnidirectionalEquation(oneBluePebbleCollection(), oneRedPebbleCollection());
    }

    public static UnidirectionalEquation OneYellowOneRedOneWhiteUnidirectionalEquation() {
        return new UnidirectionalEquation(oneYellowPebbleCollection(), oneRedOneWhitePebbleCollection());
    }

    public static UnidirectionalEquation TwoRedTwoYellowToOneWhiteOneGreenUnidirectionalEquation() {
        return new UnidirectionalEquation(twoRedTwoYellowPebbleCollection(), oneWhiteOneGreenPebbleCollection());
    }

    public static Card fiveRedWithoutFaceCard() {
        return new Card(fiveRedPebbleCollection(), false);
    }

    public static Card RRRWBWithoutFaceCard() {
        return new Card(RRRWBPebbleCollection(), false);
    }

    public static Card fiveRedWithFaceCard() {
        return new Card(fiveRedPebbleCollection(), true);
    }

    public static Card oneOfEachWithoutFaceCard() {
        return new Card(oneOfEachPebbleCollection(), false);
    }

    public static Card oneOfEachWithFaceCard() {
        return new Card(oneOfEachPebbleCollection(), true);
    }

    // Equation Table with:
    // R = B
    public static EquationTable oneEquationEquationTable() {
        return new EquationTable(List.of(oneRedAndOneBlueBidirectionalEquation()));
    }

    // Equation Table with:
    //  R = B
    // RW = Y
    public static EquationTable twoEquationsEquationTable() {
        return new EquationTable(List.of(oneRedAndOneBlueBidirectionalEquation(),
                oneRedOneWhiteAndOneYellowBidirectionalEquation()));
    }

    // Equation Table with:
    //  R = B
    // RW = Y
    // WG = RRYY
    public static EquationTable threeEquationsEquationTable() {
        return new EquationTable(List.of(oneRedAndOneBlueBidirectionalEquation(),
                oneRedOneWhiteAndOneYellowBidirectionalEquation(),
                oneWhiteOneGreenAndTwoRedTwoYellowBidirectionalEquation()));
    }

    // Card Collection with:
    // Visibles: None
    // Invisibles: None
    public static CardCollection noVisibleNoInvisibleCardCollection() {
        return new CardCollection(List.of(), List.of());
    }

    // Card Collection with:
    // Visibles: 5R without Face
    // Invisibles: None
    public static CardCollection oneVisibleNoInvisibleCardCollection() {
        return new CardCollection(List.of(fiveRedWithoutFaceCard()), List.of());
    }

    // Card Collection with:
    // Visibles: RRRWB without Face
    // Invisibles: None
    public static CardCollection oneRRRWBVisibleNoInvisibleCardCollection() {
        return new CardCollection(List.of(fiveRedWithoutFaceCard()), List.of());
    }

    // Card Collection with:
    // Visibles: 5R with Face, RWBGY without face
    // Invisibles: None
    public static CardCollection twoVisiblesNoInvisibleCardCollection() {
        return new CardCollection(List.of(fiveRedWithFaceCard(),
                oneOfEachWithoutFaceCard()), List.of());
    }

    // Card Collection with:
    // Visibles: 4 * 5R without Face
    // Invisibles: RWBGY with face
    public static CardCollection fourVisiblesOneInvisibleCardCollection() {
        return new CardCollection(List.of(fiveRedWithoutFaceCard(),
                fiveRedWithoutFaceCard(),
                fiveRedWithoutFaceCard(),
                fiveRedWithoutFaceCard()),
                List.of(oneOfEachWithFaceCard()));
    }

    public static PlayerInfo emptyWalletAndNoScorePlayerInfo() {
        return new PlayerInfo(new PebbleCollection(0), 0,"Poor",new ArrayList<>());
    }

    public static PlayerInfo fullWalletAndNoScorePlayerInfo() {
        return new PlayerInfo(new PebbleCollection(GameConstants.INITIAL_PEBBLE_COUNT_FOR_EACH_COLOR), 0,"Poor",new ArrayList<>());
    }

    public static PlayerInfo fullWalletAndTwentyScorePlayerInfo() {
        return new PlayerInfo(new PebbleCollection(GameConstants.INITIAL_PEBBLE_COUNT_FOR_EACH_COLOR), 20,"Winner",new ArrayList<>());
    }

    public static PlayerInfo twoRedThreeBlueWalletAndZeroScorePlayerInfo() {
        return new PlayerInfo(twoRedThreeBluePebbleCollection(), 0,"Player",new ArrayList<>());
    }

    public static PlayerInfo emptyWalletAndOneOfEachPebblePurchasedCardPlayerInfo() {
        return new PlayerInfo(new PebbleCollection(0), 0,"One Card", List.of(oneOfEachWithoutFaceCard()));
    }

    public static PlayerInfo emptyWalletAndRRRWBPurchasedCardPlayerInfo() {
        return new PlayerInfo(new PebbleCollection(0), 0,"One Card", List.of(RRRWBWithoutFaceCard()));
    }

    public static IPlayer maxPointsPlayer(String name) {
        return new Player(new MaxPointsStrategy(), name);
    }

    public static IPlayer maxCardsPlayer(String name) {
        return new Player(new MaxCardsStrategy(), name);
    }

    public static IPlayer useNonExistentEquationCheatPlayer() {
        return new CheatPlayer(new MaxPointsStrategy(), "Non Existent Equation", Cheat.USE_NON_EXISTENT_EQUATION);
    }

    public static IPlayer bankCannotTradeCheatPlayer() {
        return new CheatPlayer(new MaxPointsStrategy(), "Bank Cannot Trade", Cheat.BANK_CANNOT_TRADE);
    }

    public static IPlayer walletCannotTradeCheatPlayer() {
        return new CheatPlayer(new MaxPointsStrategy(), "Wallet Cannot Trade", Cheat.WALLET_CANNOT_TRADE);
    }

    public static IPlayer buyUnavailableCardCheatPlayer() {
        return new CheatPlayer(new MaxPointsStrategy(), "Buy Unavailable Card", Cheat.BUY_UNAVAILABLE_CARD);
    }

    public static IPlayer walletCannotBuyCardCheatPlayer() {
        return new CheatPlayer(new MaxPointsStrategy(), "Wallet Cannot Buy Card", Cheat.WALLET_CANNOT_BUY_CARD);
    }

    public static IPlayer setupExceptionPlayer() {
        return new ExceptionPlayer(new MaxPointsStrategy(), "Setup", MethodName.SETUP);
    }

    public static IPlayer requestPebbleOrTradesExceptionPlayer() {
        return new ExceptionPlayer(new MaxPointsStrategy(), "Request Pebble Or Trades", MethodName.REQUEST_PEBBLE_OR_TRADES);
    }

    public static IPlayer requestCardsExceptionPlayer() {
        return new ExceptionPlayer(new MaxPointsStrategy(), "Request Cards", MethodName.REQUEST_CARDS);
    }

    public static IPlayer winExceptionPlayer() {
        return new ExceptionPlayer(new MaxPointsStrategy(), "Win", MethodName.WIN);
    }

    public static List<IPlayer> threeNormalPlayers() {
        return List.of(maxCardsPlayer("p1"), maxCardsPlayer("p2"), maxPointsPlayer("p3"));
    }

    public static List<IPlayer> twoNormalOneExceptionPlayers() {
        return List.of(maxCardsPlayer("p1"), setupExceptionPlayer(), maxPointsPlayer("p2"));
    }

    public static List<IPlayer> threeExceptionPlayers() {
        return List.of(requestPebbleOrTradesExceptionPlayer(), requestCardsExceptionPlayer(), winExceptionPlayer());
    }

    public static List<IPlayer> oneNormalTwoCheatPlayers() {
        return List.of(maxPointsPlayer("p1"), useNonExistentEquationCheatPlayer(), bankCannotTradeCheatPlayer());
    }

    public static List<IPlayer> threeCheatPlayers() {
        return List.of(walletCannotTradeCheatPlayer(), buyUnavailableCardCheatPlayer(), walletCannotBuyCardCheatPlayer());
    }

    public static List<PlayerInfo> threeNoPebblesPlayerInfos() {
        PlayerInfo p1 = new PlayerInfo(oneRedPebbleCollection(), 1, "P1", new ArrayList<>());
        PlayerInfo p2 = new PlayerInfo(oneYellowPebbleCollection(), 2, "P2", new ArrayList<>());
        PlayerInfo p3 = new PlayerInfo(oneBluePebbleCollection(), 1, "P3", new ArrayList<>());
        return new ArrayList<>(List.of(p1, p2, p3));
    }

    // P1: 5 for each , score : 1
    // P2: 3 for each , score : 2
    // P3: 1 for each , score : 1
    public static List<PlayerInfo> threeLotsPebblesPlayerInfos() {
        PlayerInfo p1 = new PlayerInfo(new PebbleCollection(5), 1, "P1", new ArrayList<>());
        PlayerInfo p2 = new PlayerInfo(new PebbleCollection(3), 2, "P2", new ArrayList<>());
        PlayerInfo p3 = new PlayerInfo(new PebbleCollection(1), 1, "P3", new ArrayList<>());
        return new ArrayList<>(List.of(p1, p2, p3));
    }

    public static List<PlayerInfo> threeContainWinPlayerInfos() {
        PlayerInfo p1 = new PlayerInfo(new PebbleCollection(5), 20, "P1", new ArrayList<>());
        PlayerInfo p2 = new PlayerInfo(new PebbleCollection(3), 2, "P2", new ArrayList<>());
        PlayerInfo p3 = new PlayerInfo(new PebbleCollection(1), 1, "P3", new ArrayList<>());
        return new ArrayList<>(List.of(p1, p2, p3));
    }

    // Bank : 3 of each
    // Cards: 5R without Face
    // invisible : empty
    // PlayerInfos : empty
    // Player: empty
    public static GameState noPlayersGameState() {
        return new GameState(new PebbleCollection(3), oneVisibleNoInvisibleCardCollection(),
                new ArrayDeque<>(), List.of());
    }

    // Bank : 0 of each
    // Cards: 5R without Face
    // invisible : empty
    // PlayerInfos :
    // Poor: Wallet : empty , score : 0
    // Player:
    // max point player
    public static GameState emptyBankGameState() {
        return new GameState(new PebbleCollection(0), oneVisibleNoInvisibleCardCollection(),
                new ArrayDeque<>(List.of(emptyWalletAndNoScorePlayerInfo())), List.of(maxPointsPlayer("Poor")));
    }

    // Bank : 3 of each
    // Cards: 5R without Face
    // invisible : empty
    // PlayerInfos :
    // Winner: Wallet : 20 of each , score : 20
    // Player:
    // max point player
    public static GameState winnerGameState() {
        return new GameState(new PebbleCollection(3), oneVisibleNoInvisibleCardCollection(),
                new ArrayDeque<>(List.of(fullWalletAndTwentyScorePlayerInfo())), List.of(maxPointsPlayer("Winner")));
    }

    // Bank : 3 of each
    // Cards: 5R without Face
    // invisible : empty
    // PlayerInfos :
    // Poor: Wallet : empty , score : 0
    // Player:
    // max point player
    public static GameState noCardsGameState() {
        return new GameState(new PebbleCollection(3), noVisibleNoInvisibleCardCollection(),
                new ArrayDeque<>(List.of(emptyWalletAndNoScorePlayerInfo())), List.of(maxPointsPlayer("Poor")));
    }

    // Bank : 0
    // Cards: RRRRR
    // invisible :
    // PlayerInfos :
    // P1: R , score : 1
    // P2: Y , score : 1
    // P3: B , score : 1
    // Player:
    // max card player
    // max card player
    // max point player
    public static GameState noActionGameState() {
        PebbleCollection bank = new PebbleCollection(0);
        return new GameState(bank, oneVisibleNoInvisibleCardCollection(),
                new ArrayDeque<>(threeNoPebblesPlayerInfos()), threeNormalPlayers());
    }

    // Bank : 3 of each
    // Cards: RRRRR no face, RRRRR no face, RRRRR no face, RRRRR no face
    // invisible : RWBGY face
    // PlayerInfos :
    // P1: 5 for each , score : 1
    // P2: 3 for each , score : 2
    // P3: 1 for each , score : 1
    // Player:
    // max card player
    // max card player
    // max point player
    public static GameState canBuyCardGameState() {
        PebbleCollection bank = new PebbleCollection(3);
        return new GameState(bank, fourVisiblesOneInvisibleCardCollection(),
                new ArrayDeque<>(threeLotsPebblesPlayerInfos()), threeNormalPlayers());
    }

    // Bank : 3 of each
    // Cards: RRRRR no face, RRRRR no face, RRRRR no face, RRRRR no face
    // invisible : RWBGY face
    // PlayerInfos :
    // P1: 5 for each , score : 1
    // P2: 3 for each , score : 2
    // P3: 1 for each , score : 1
    // Player:
    // max card player
    // has exception in setUp
    // max point player
    public static GameState haveExceptionGameState() {
        PebbleCollection bank = new PebbleCollection(3);
        return new GameState(bank, fourVisiblesOneInvisibleCardCollection(),
                new ArrayDeque<>(threeLotsPebblesPlayerInfos()), twoNormalOneExceptionPlayers());
    }

    // Bank : 3 of each
    // Cards: 5R without Face
    // PlayerInfos :
    // P1: Empty wallet, score : 0, Purchased Cards: RRRWB
    // P2: Empty wallet, score : 0, Purchased Cards: RWYBG
    // P3: Wallet:RRBBB, score : 0, Purchased Cards: None
    // Player:
    // max card player
    // max card player
    // max point player
    public static GameState bonusGameState() {
        Queue<PlayerInfo> players =  new LinkedList<>(
                Arrays.asList(emptyWalletAndRRRWBPurchasedCardPlayerInfo(), emptyWalletAndOneOfEachPebblePurchasedCardPlayerInfo(),
                        twoRedThreeBlueWalletAndZeroScorePlayerInfo()));
        return new GameState(new PebbleCollection(3), oneVisibleNoInvisibleCardCollection(),
                players , threeNormalPlayers());
    }

    // Bank: empty
    // Active Player:
    //   Wallet: empty
    //   Score: 0
    // Remaining Scores: empty
    // Visible Cards:
    //   5R with face
    public static TurnState emptyWalletEmptyBankOneCard() {
        return new TurnState(new PebbleCollection(0), emptyWalletAndNoScorePlayerInfo(),
                List.of(), List.of(fiveRedWithFaceCard()));
    }

    // Bank: empty
    // Active Player:
    //   Wallet: 20 of each
    //   Score: 0
    // Remaining Scores: empty
    // Visible Cards:
    //   5R with face
    public static TurnState fullWalletEmptyBankOneCard() {
        return new TurnState(new PebbleCollection(0), fullWalletAndNoScorePlayerInfo(),
                List.of(), List.of(fiveRedWithFaceCard()));
    }

    // Bank: 20 of each
    // Active Player:
    //   Wallet: empty
    //   Score: 0
    // Remaining Scores: empty
    // Visible Cards:
    //   5R with face
    public static TurnState emptyWalletFullBankOneCard() {
        return new TurnState(new PebbleCollection(GameConstants.INITIAL_PEBBLE_COUNT_FOR_EACH_COLOR),
                emptyWalletAndNoScorePlayerInfo(),
                List.of(), List.of(fiveRedWithFaceCard()));
    }

    // Bank: 20 of each
    // Active Player:
    //   Wallet: 20 of each
    //   Score: 0
    // Remaining Scores: empty
    // Visible Cards:
    //   5R with face
    public static TurnState fullWalletFullBankOneCard() {
        return new TurnState(new PebbleCollection(GameConstants.INITIAL_PEBBLE_COUNT_FOR_EACH_COLOR),
                fullWalletAndNoScorePlayerInfo(),
                List.of(), List.of(fiveRedWithFaceCard()));
    }

    // Bank: 20 of each
    // Active Player:
    //   Wallet: 20 of each
    //   Score: 0
    // Remaining Scores: empty
    // Visible Cards:
    //   5R with face
    //   RBWGY without face
    public static TurnState fullWalletFullBankTwoCards() {
        return new TurnState(new PebbleCollection(GameConstants.INITIAL_PEBBLE_COUNT_FOR_EACH_COLOR),
                fullWalletAndNoScorePlayerInfo(),
                List.of(), List.of(fiveRedWithFaceCard(), oneOfEachWithoutFaceCard()));
    }

    // Bank: 20 of each
    // Active Player:
    //   Wallet: 2R3B
    //   Score: 0
    // Remaining Scores: empty
    // Visible Cards:
    //   5R with face
    public static TurnState twoRedThreeBlueWalletFullBankTwoCards() {
        return new TurnState(new PebbleCollection(GameConstants.INITIAL_PEBBLE_COUNT_FOR_EACH_COLOR),
                twoRedThreeBlueWalletAndZeroScorePlayerInfo(),
                List.of(), List.of(fiveRedWithFaceCard(), oneOfEachWithoutFaceCard()));
    }

    // [[R=W]]
    public static String oneEquationTableString() {
        return oneEquationEquationTable().toJson().toString();
    }

//    public static String setupCallString
    public static JsonArray constructJSONmessage(String method, JsonElement arguments) {
        JsonArray a = new JsonArray();
        a.add(method);
        JsonArray b = new JsonArray();
        b.add(arguments);
        a.add(b);
        return a;
    }
}
