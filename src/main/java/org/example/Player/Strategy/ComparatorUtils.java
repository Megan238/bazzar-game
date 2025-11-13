package org.example.Player.Strategy;

import org.example.Common.Card;

import java.util.List;

// Comparator Util class for comparison
public class ComparatorUtils {
    // Card c is less than card d if
    // c and d don’t both come with a face and c doesn’t display one; or
    //if c’s pebbles considered as a wallet is less than d’s pebbles considered as a wallet.
    public static int compareCards(List<Card> cards1, List<Card> cards2) {
        if (cards1.size() < cards2.size()) {
            return -1;
        }
        if (cards2.size() < cards1.size()) {
            return 1;
        }

        for (int i = 0; i < cards1.size(); i += 1) {
            if (cards1.get(i).isLessThan(cards2.get(i)) < 0) {
                return -1;
            } else if (cards1.get(i).isLessThan(cards2.get(i)) > 0) {
                return 1;
            }
        }
        return 0;
    }

}
