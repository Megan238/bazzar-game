package org.example.Player.Strategy;

import org.example.Common.Action.Action;
import org.example.Common.Action.BuyCard;
import org.example.Common.Action.DoExchange;
import org.example.Common.*;
import org.example.Common.GameConstants;

import java.util.*;

// An Abstract class for Strategies that utilize the tie-breaking strategy
abstract class AbstractTieBreakStrategy implements IStrategy {
    private EquationTable equations;

    public AbstractTieBreakStrategy() {
    }

    public boolean shouldDrawRandomPebble(TurnState turnState) {
        return this.equations.filterEquations(turnState.showPlayerWallet(),
                turnState.getBankCopy()).isEmpty() && turnState.getBankCopy().pebblesLeft() > 0;
    }

    public void setEquations(EquationTable equations) {
        this.equations = equations;
    }

    // Returns the best exchanges exchanges
    public List<Action> findBestExchanges(TurnState turnState) {
        // generates every possible sequence of exchanges and maps to every possible sequence of card purchases
        // and converts them into a list of ActionSequences
        List<ActionSequence> possibilities = this.getAllActionSequences(turnState.showPlayerWallet(),
                turnState.getBankCopy(), turnState.getVisibleCardsCopy());

        int maxGoal = possibilities.stream()
                .mapToInt((rp) -> weight(rp.getCards(), applyExchangesToWallet(rp.getExchanges(),
                        turnState.showPlayerWallet(),
                        turnState.getBankCopy()) , turnState.getBankCopy()))
                .max()
                .orElse(0);

        List<ActionSequence> filteredGreedy =
                possibilities.stream().filter((rp) -> weight(rp.getCards(),
                        applyExchangesToWallet(rp.getExchanges(), turnState.showPlayerWallet(), turnState.getBankCopy()),
                        turnState.getBankCopy()) == maxGoal).toList();

        ActionSequence afterTiebreak = tiebreakExchanges(filteredGreedy, turnState);

        // convert to a list of actions
        List<Action> result = new ArrayList<>();
        for (UnidirectionalEquation e : afterTiebreak.getExchanges().getUnidirectionalEquation()) {
            result.add(new DoExchange(e));
        }
        return result;
    }

    // Find the cards that achieve maximize the weight and tiebreak
    public List<Action> findBestCards(TurnState turnState) {
        // each EquationTable in this list represents a unique sequence of exchanges
        List<List<Card>> cards = this.getAllCardSequences(new ArrayList<>(), turnState.showPlayerWallet(),
                        turnState.getVisibleCardsCopy(), turnState.getBankCopy());
        // List<PebbleCollection> p =
        int maxGoal = cards.stream()
                .mapToInt((cardList) -> weight(cardList, turnState.showPlayerWallet(), turnState.getBankCopy()))
                .max()
                .orElse(0);

        List<List<Card>> filteredGreedy =
                cards.stream().filter((card) -> weight(card, turnState.showPlayerWallet(),
                        turnState.getBankCopy()) == maxGoal).toList();

        List<ActionSequence> sequences = new ArrayList<>();
        for (List<Card> c : filteredGreedy) {
            sequences.add(new ActionSequence(new EquationTable(new ArrayList<>()),
                    c, this.calculateCardsPoints(c, turnState.showPlayerWallet(), turnState.getBankCopy())));
        }

        List<ActionSequence> breakTies = tiebreakCard(sequences, turnState);
        List<Action> result = new ArrayList<>();
        for (Card c : breakTies.get(0).getCards()) {
            result.add(new BuyCard(c));
        }
        return result;
    }

    // Returns a list of ActionSequences that is possible with the given wallet, bank, and visible cards
    // For each possible sequence of exchanges (including the empty sequence),
    // it will compute all possible sequence of card purchases,
    // calculate the point cost, and return a list of ActionSequences
    // Will always contain an ActionSequence with an empty list of exchanges + empty list of card purchases
    private List<ActionSequence> getAllActionSequences(PebbleCollection wallet, PebbleCollection bank,
                                                       List<Card> visibleCards) {
        List<ActionSequence> result = new LinkedList<>();
        List<EquationTable> allPossibleEquations = this.getAllEquationsSequences(new ArrayList<>(), wallet, bank);
        // gets card sequences per exchange sequence and packs them into a list of Action Sequences
        int maxWeight = -1;
        for (EquationTable e : allPossibleEquations) {
            PebbleCollection walletCopy = wallet.getCopy();
            PebbleCollection bankCopy = bank.getCopy();
            e.useEquationTable(walletCopy, bankCopy);
            List<List<Card>> cardSequence = this.getAllCardSequences(new ArrayList<>(), walletCopy, visibleCards, bankCopy);
            for (List<Card> cards : cardSequence) {
                int weight = this.weight(cards, walletCopy.getCopy(), bankCopy.getCopy());
                int point = this.calculateCardsPoints(cards, walletCopy.getCopy(), bankCopy.getCopy());
               if (weight > maxWeight) {
                    maxWeight = weight;
                    result = new LinkedList<>();
                    result.add(new ActionSequence(e, cards, point));
                } else if (weight == maxWeight){
                    result.add(new ActionSequence(e, cards, point));
                }
            }
        }

        return result;
    }

    // Criteria of the strategy's goal
    protected abstract int weight(List<Card> cards, PebbleCollection wallet, PebbleCollection bank);

    // Given an accumulator, player wallet, and bank, return every possible sequence of exchanges
    // An empty equation list will always be in the resulting possibilities, so this will always return a list at least size 1
    // The accumulator represents our currently accumulated sequence of exchanges.
    // Always return sequence of exchanges that can be exchanged in order from the initial turnstate wallet
    private List<EquationTable> getAllEquationsSequences(List<UnidirectionalEquation> currentEquations,
                                                         PebbleCollection wallet, PebbleCollection bank) {
        List<EquationTable> result = new ArrayList<>();
        if (currentEquations.size() < 4) {
            for (UnidirectionalEquation e : this.equations.filterEquations(wallet, bank)) {
                PebbleCollection bankCopy = bank.getCopy();
                PebbleCollection walletCopy = wallet.getCopy();
                currentEquations.add(e);
                e.useThisEquation(walletCopy, bankCopy);
                result.addAll(this.getAllEquationsSequences(currentEquations, walletCopy, bankCopy));
                currentEquations.remove(currentEquations.size() - 1);
            }
        }

        result.add(new EquationTable(new ArrayList<>(currentEquations)));
        return result;
    }

    // Given an accumulator, player wallet, and remaining visible cards, return every possible sequence of card purchases
    // The empty card sequence is always returned
    // The accumulator represents our currently accumulated sequence of exchanges.
    private List<List<Card>> getAllCardSequences(List<Card> currentCards, PebbleCollection wallet,
                                                 List<Card> remainingCards, PebbleCollection bank) {
        List<List<Card>> result = new ArrayList<>();
        for (Card c : remainingCards) {
            if (c.canBuyCard(wallet)) {
                currentCards.add(c);
                List<Card> updatedVisibleCards = new ArrayList<>(remainingCards);
                updatedVisibleCards.remove(c);
                PebbleCollection myWalletCopy = wallet.getCopy();
                PebbleCollection bankCopy = bank.getCopy();
                c.buyCard(myWalletCopy, bankCopy);
                result.addAll(getAllCardSequences(currentCards, myWalletCopy, updatedVisibleCards, bankCopy));
                currentCards.remove(currentCards.size() - 1); // undo
            }
        }

        result.add(new ArrayList<>(currentCards));
        return result;
    }

    // calculates the points gained from a given list of cards based on this wallet and the bank's
    // will not change wallet and bank
    protected int calculateCardsPoints(List<Card> cards, PebbleCollection walletAfterExchange, PebbleCollection bankAfterExchange) {
        PebbleCollection walletCopy = walletAfterExchange.getCopy();
        PebbleCollection bankCopy = bankAfterExchange.getCopy();
        int points = 0;
        for (Card c : cards) {
             points += c.calculatePurchasePoints(walletCopy.pebblesLeft(), GameConstants.SCORING_MATRIX);
             c.buyCard(walletCopy, bankCopy);
        };
        return points;
    }

    // given a list of ActionSequences, tie breaks exchanges + purchases and returns best
    private ActionSequence tiebreakExchanges(List<ActionSequence> possibilities, TurnState turnState) {
        // 1. from equivalent candidates, pick the ones that need the smallest number of trades;
        int smallestSize = possibilities.stream()
                .mapToInt(et -> et.getExchanges().getEquationsCopy().size())
                .min()
                .orElse(4);
        List<ActionSequence> smallestTrades = 
                possibilities.stream().filter((rp) -> rp.getExchanges().getEquationsCopy().size() == smallestSize).toList();

        // 2. from the remaining equivalent candidates, use the tie-breaker for card purchases;
        List<ActionSequence> breakCard = new ArrayList<>(tiebreakCard(smallestTrades, turnState));

        // 3. if this still leaves a non-singleton set of equal candidates, pick the one that uses the
        // smallest sequence of pebble-exchanges.
        breakCard.sort((actionSeq1, actionSeq2) -> actionSeq1.getExchanges().compareExchange(actionSeq2.getExchanges()));
        return breakCard.get(0);
    }

    // Tiebreak for a sequence of purchases Cards
    private List<ActionSequence> tiebreakCard(List<ActionSequence> allPossibleSequences, TurnState turnState) {
        // 1. filter records with the maximum points
        List<ActionSequence> maxPointSequences = this.filterByMaxCardPoints(allPossibleSequences);

        // map each ActionSequence in maxPointSequences to corresponding wallet.
        List<PebbleCollection> maxPointSequencesWallets = maxPointSequences.stream()
                .map((rp) -> rp.applyActionSequence(turnState.showPlayerWallet(), turnState.getBankCopy()))
                .toList();

        // 2. keeps player wallets with the maximum size remaining
        List<PebbleCollection> maxWallets = this.filterByMaxSizeWallets(maxPointSequencesWallets);

        // If only one wallet with max size, return corresponding ActionSequences
        if (maxWallets.size() == 1) {
            return List.of(maxPointSequences.get(maxPointSequencesWallets.indexOf(maxWallets.get(0))));
        }

        // 3. keeps player wallets with the "smallest" wallet
        List<PebbleCollection> smallestWallets = this.filterSmallestWallets(maxWallets);

        // if only one wallet, return corresponding record
        if (smallestWallets.size() == 1) {
            return List.of(maxPointSequences.get(maxPointSequencesWallets.indexOf(smallestWallets.get(0))));
        }

        // 4. find the smallest card sequence
        return this.findSmallestCardSequences(smallestWallets, maxPointSequences, maxPointSequencesWallets);
    }

    // Applies the given EquationTable to the wallet and returns it
    private PebbleCollection applyExchangesToWallet(EquationTable et, PebbleCollection wallet, PebbleCollection bank) {
        for (IEquation e : et.getEquationsCopy()) {
            e.useThisEquation(wallet, bank);
        }

        return wallet;
    }

    // eliminates the action sequences that do not yield the most amount of points
    private List<ActionSequence> filterByMaxCardPoints(List<ActionSequence> allPossibleSequences) {
        int maxPoint = allPossibleSequences.stream()
                .mapToInt(ActionSequence::getPoints)
                .max()
                .orElseThrow();
        return allPossibleSequences.stream()
                .filter(record -> record.getPoints() == maxPoint)
                .toList();
    }

    // eliminates the wallet that do not have the maximum size (Pebbles left)
    private List<PebbleCollection> filterByMaxSizeWallets(List<PebbleCollection> wallets) {
        int maxSize = wallets.stream()
                .mapToInt(PebbleCollection::pebblesLeft)
                .max()
                .orElseThrow();
        return wallets.stream()
                .filter(wallet -> wallet.pebblesLeft() == maxSize)
                .toList();
    }

    // keeps the wallets that are the "smallest"
    private List<PebbleCollection> filterSmallestWallets(List<PebbleCollection> maxWallets) {
        String smallestColorString = maxWallets.stream()
                .map(PebbleCollection::walletToSortedString)
                .min(String::compareTo)
                .orElseThrow();
        return maxWallets.stream()
                .filter(wallet -> wallet.walletToSortedString().equals(smallestColorString))
                .toList();
    }

    // each wallet in sequencesWallet is mapped to the corresponding ActionSequence in sequences list
    // return list of smallest card sequences sorted from smallest to largest
    private List<ActionSequence> findSmallestCardSequences(List<PebbleCollection> smallestWallets,
            List<ActionSequence> sequences,
            List<PebbleCollection> sequencesWallets) {

        // put all the ActionSequences with the smallest wallets into one list
        List<ActionSequence> actionSequences = new ArrayList<>();
        for (PebbleCollection wallet : smallestWallets) {
            int index = sequencesWallets.indexOf(wallet);
            actionSequences.add(sequences.get(index));
        }

        actionSequences.sort((record1, record2) -> ComparatorUtils.compareCards(record1.getCards(), record2.getCards()));

        List<ActionSequence> result = new ArrayList<>();
        ActionSequence prev = actionSequences.get(0);
        result.add(prev);
        for (int i = 1; i < actionSequences.size(); i++) {
            if (ComparatorUtils.compareCards(prev.getCards(), actionSequences.get(i).getCards()) == 0) {
                result.add(actionSequences.get(i));
            } else {
                break;
            }
        }

        return result;
    }


}
