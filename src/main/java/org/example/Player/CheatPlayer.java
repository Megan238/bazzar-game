package org.example.Player;

import org.example.Common.Action.DoExchange;
import org.example.Common.*;

import org.example.Common.Action.Action;
import org.example.Common.Action.BuyCard;
import org.example.Player.Strategy.IStrategy;

import java.util.ArrayList;
import java.util.List;

public class CheatPlayer extends Player {
    private final Cheat cheat;

    public CheatPlayer(IStrategy s, String name, Cheat cheat) {
        super(s, name);
        this.cheat = cheat;
    }

    @Override
    public List<Action> requestPebbleOrTrades(TurnState turnState) {
        return switch (this.cheat) {
            case USE_NON_EXISTENT_EQUATION -> this.useNonExistentEquation();
            case BANK_CANNOT_TRADE, WALLET_CANNOT_TRADE -> this.cannotTrade(turnState);
            default -> super.requestPebbleOrTrades(turnState);
        };
    }

    // Returns a list of actions where there is a single exchange that is non-existent
    private List<Action> useNonExistentEquation() {
        PebbleCollection impossibleSide = new PebbleCollection(0);
        return new ArrayList<>(List.of(new DoExchange(new UnidirectionalEquation(impossibleSide, impossibleSide))));
    }

    // Returns a list of actions where there is a single exchange from the given rules that cannot be done or if
    // not found, follows the strategy
    private List<Action> cannotTrade(TurnState turnState) {
        PebbleCollection largestCollection = new PebbleCollection(GameConstants.INITIAL_PEBBLE_COUNT_FOR_EACH_COLOR);
        List<UnidirectionalEquation> allRules = this.eqs.filterEquations(largestCollection, largestCollection);
        PebbleCollection bank, wallet;
        if (cheat == Cheat.BANK_CANNOT_TRADE) {
            // only care if the bank cannot trade, so wallet should be maxed
            bank = turnState.getBankCopy();
            wallet = largestCollection;
        } else {
            // only care if the wallet cannot trade, so bank should be maxed
            bank = largestCollection;
            wallet = turnState.showPlayerWallet();
        }
        for (UnidirectionalEquation exchange : allRules) {
            if (!exchange.canUseEquation(wallet, bank)) {
                return new ArrayList<>(List.of(new DoExchange(exchange)));
            }
        }
        return super.requestPebbleOrTrades(turnState);
    }

    @Override
    public List<Action> requestCards(TurnState turnState) {
        return switch (this.cheat) {
            case BUY_UNAVAILABLE_CARD -> this.buyUnavailableCard();
            case WALLET_CANNOT_BUY_CARD -> this.walletCannotBuyCard(turnState);
            default -> super.requestCards(turnState);
        };
    }

    // Returns a list of actions where there is a single card that is non-existent
    private List<Action> buyUnavailableCard() {
        return new ArrayList<>(List.of(new BuyCard(new Card(new PebbleCollection(0), true))));
    }

    // Returns a list of actions that contains a card that the wallet cannot afford or if
    // not found, follows the strategy
    private List<Action> walletCannotBuyCard(TurnState turnState) {
        for (Card card : turnState.getVisibleCardsCopy()) {
            if (!card.canBuyCard(turnState.showPlayerWallet())) {
                return new ArrayList<>(List.of(new BuyCard(card)));
            }
        }
        return super.requestCards(turnState);
    }
}
