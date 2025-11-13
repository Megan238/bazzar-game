package org.example.Common;

public class GameConstants {
//    public static final EquationTable EQUATIONS = new EquationTable();
    public static final int MAX_POINTS = 20;
    public static final int MIN_PLAYERS = 2;
    public static final int MAX_PLAYERS = 6;
    public static final int VISIBLE_CARDS = 4;
    public static final int MIN_PEBBLES_PER_EQUATION_SIDE = 1;
    public static final int MAX_PEBBLES_PER_EQUATION_SIDE = 4;
    // pointRule is the rule that first row is the points for 0 pebbles left,
    // second is for 1 pebbles left...., if the pebbles left is large that number
    // of row in pointRules , we use last row
    public static final int[][] SCORING_MATRIX = {{5, 8},{3, 5}, {2, 3}, {1, 2}};
    public static final int CARD_PEBBLE_COUNT = 5;
    public static final boolean deterministic = true;
    public static final int INITIAL_PEBBLE_COUNT_FOR_EACH_COLOR = 20;
    public static final int PLAYER_MOVE_TIMEOUT_IN_SECONDS = 4;
    public static final int RWB_BONUS_POINTS = 10;
    public static final int SEY_BONUS_POINTS = 50;
    public static final int SERVER_NUM_WAITING_PERIODS = 2;
    public static final int SERVER_CLIENT_NAME_TIMEOUT_IN_SECONDS = 3;
    public static final int SERVER_WAITING_PERIOD_DURATION_IN_SECONDS = 20;


}
