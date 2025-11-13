package org.example.Common;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

import java.util.List;
import java.util.Objects;

/**
 * Represents an equation that goes from left to right
 */
public class UnidirectionalEquation implements IEquation {
    private final PebbleCollection leftSide;
    private final PebbleCollection rightSide;

    public UnidirectionalEquation(PebbleCollection leftSide, PebbleCollection rightSide) {
        this.leftSide = leftSide;
        this.rightSide = rightSide;
    }

    @Override
    public boolean canUseEquation(PebbleCollection playerWallet, PebbleCollection bank) {
        return this.leftSide.isSubset(playerWallet) && this.rightSide.isSubset(bank);
    }

    // applies this equation to the wallet and update the bank. mutates the given wallet and bank
    public boolean useThisEquation(PebbleCollection wallet, PebbleCollection bank) {
        if (this.canUseEquation(wallet, bank)) {
            wallet.removePebbles(this.getLeftSideCopy());
            bank.removePebbles(this.getRightSideCopy());
            bank.addPebbles(this.getLeftSideCopy());
            wallet.addPebbles(this.getRightSideCopy());
            return true;
        } else {
            return false;
        }

    }

    @Override
    public PebbleCollection getLeftSideCopy() {
        return this.leftSide.getCopy();
    }

    @Override
    public PebbleCollection getRightSideCopy() {
        return this.rightSide.getCopy();
    }

    @Override
    public String getSymbol() {
        return "→";
    }

//    public String toString() {
//        return "[" + this.getLeftSideCopy().toString() + "," + this.getRightSideCopy().toString() + "]";
//    }

    public void addIfUniDirectional(List<UnidirectionalEquation> list) {
        list.add(this);
    }

    public int compareUni(UnidirectionalEquation other) {
        if (this.leftSide.compareWallet(other.leftSide) == 0) {
            return this.rightSide.compareWallet(other.rightSide);
        } else {
            return this.leftSide.compareWallet(other.leftSide);
        }
    }

    public boolean sameEquation(UnidirectionalEquation ue) {
        return this.leftSide.samePebbleCollection(ue.leftSide) &&
                this.rightSide.samePebbleCollection(ue.rightSide);
    }

    public List<UnidirectionalEquation> toRules() {
        return List.of(this);
    }

    public JsonElement toJson() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(this.leftSide.toJson());
        jsonArray.add(this.rightSide.toJson());
        return jsonArray;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnidirectionalEquation otherEquation)) {
            return false;
        }
        return this.leftSide.equals(otherEquation.leftSide) && this.rightSide.equals(otherEquation.rightSide);
    }

}