package org.example.Common;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

import java.util.*;

/**
 * An equation that can be used left to right or right to left
 */
public class BidirectionalEquation implements IEquation {
    private final PebbleCollection leftSide;
    private final PebbleCollection rightSide;
    private final Random rand = new Random();

    public BidirectionalEquation() {
        this.leftSide = new PebbleCollection();
        this.rightSide = new PebbleCollection();
        this.setupEquation();
    }

    public BidirectionalEquation(PebbleCollection leftSide, PebbleCollection rightSide) {
        this.leftSide = leftSide.getCopy();
        this.rightSide = rightSide.getCopy();
    }

    @Override
    public String getSymbol() {
        return "↔";
    }

    @Override
    public PebbleCollection getLeftSideCopy() {
        return new PebbleCollection(this.leftSide.getPebblesMapCopy());
    }

    @Override
    public PebbleCollection getRightSideCopy() {
        return new PebbleCollection(this.rightSide.getPebblesMapCopy());
    }

    @Override
    public boolean canUseEquation(PebbleCollection playerWallet, PebbleCollection bank) {
        return this.leftSide.isSubset(playerWallet) && this.rightSide.isSubset(bank)
                || this.rightSide.isSubset(playerWallet) && this.leftSide.isSubset(bank);
    }

    /**
     * Randomly generates an equation, no same pebble color on both sides, each side pebbles are 1 <= pebbles <= 4
     */
    private void setupEquation() {
        List<Pebble> colors = new ArrayList<>(List.of(Pebble.values()));
        // puts a random color into the PebbleCollection with a random quantity
        this.leftSide.putPebbleQuantity(colors.remove(this.rand.nextInt(colors.size())), randomQuantity(4));
        this.rightSide.putPebbleQuantity(colors.remove(this.rand.nextInt(colors.size())), randomQuantity(4));

        while (colors.size() > 0) {
            Pebble pebble = colors.remove(colors.size() - 1);
            PebbleCollection side = this.rand.nextBoolean() ? this.leftSide : this.rightSide;
            boolean toAdd = this.rand.nextBoolean();
            if (toAdd) {
                side.putPebbleQuantity(pebble, randomQuantity(4 - side.getPebblesMapCopy().values()
                        .stream().mapToInt(Integer::intValue).sum()));
            }
        }
    }

    // Returns a random quantity between
    private int randomQuantity(int spaceLeft) {
        int i = this.rand.nextInt(100);
        if (i < 60) return Math.min(1, spaceLeft);
        else if (i < 80) return Math.min(2, spaceLeft);
        else if (i < 90) return Math.min(3, spaceLeft);
        else return Math.min(4, spaceLeft);
    }

    // this is bi-directional, we cannot use directly
    public boolean useThisEquation(PebbleCollection wallet, PebbleCollection bank) {
        return false;
    }


    public void addIfUniDirectional(List<UnidirectionalEquation> list) {
    }

    public List<UnidirectionalEquation> toRules() {
        return Arrays.asList(new UnidirectionalEquation(this.leftSide, this.rightSide),
                new UnidirectionalEquation(this.rightSide, this.leftSide));
    }

    public JsonElement toJson() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(this.leftSide.toJson());
        jsonArray.add(this.rightSide.toJson());
        return jsonArray;
    }


}