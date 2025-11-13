package org.example.Common;

import com.google.gson.Gson;
import com.google.gson.JsonElement;

import java.util.*;

/**
 * Represents a collection of pebbles.
 * The Map will always be initialized to have all the values of the Pebble Enum as keys, default value 0.
 */
public class PebbleCollection {
    private final Map<Pebble, Integer> pebbles;
    private int size;

    public PebbleCollection(Map<Pebble, Integer> pebbles) {
        this.pebbles = new HashMap<>(pebbles);
        for (Pebble color : Pebble.values()) {
            this.size += pebbles.getOrDefault(color,0);
            this.pebbles.putIfAbsent(color, 0);
        }
    }

    public PebbleCollection() {
        this(0);
    }

    public PebbleCollection(int startingQuantity) {
        this.pebbles = new HashMap<>();
        for (Pebble color : Pebble.values()) {
            this.size += startingQuantity;
            this.pebbles.put(color, startingQuantity);
        }
    }

    public Map<Pebble, Integer> getPebblesMapCopy() {
        return new HashMap<>(this.pebbles);
    }

    public PebbleCollection getCopy() {
        return new PebbleCollection(this.pebbles);
    }

    // gets pebbles as a list of pebble colors
    public List<Pebble> getPebblesAsList() {
        List<Pebble> pebbles = new ArrayList<>();
        for (Pebble pebble : this.pebbles.keySet()) {
            for (int count = 0; count < this.pebbles.get(pebble); count++) {
                pebbles.add(pebble);
            }
        }
        return pebbles;
    }

    public int pebblesLeft() {
        return size;
    }

    public void putPebbleQuantity(Pebble color, int quantity) {
        this.pebbles.put(color, quantity);
    }

    public int getPebbleCount(Pebble color) {
        return this.pebbles.get(color);
    }

    private void addPebbleQuantity(Pebble color, int quantity) {
        this.pebbles.put(color, this.pebbles.getOrDefault(color,0) + quantity);
        this.size += quantity;
    }

    public void addPebbles(PebbleCollection toAddPebbles) {
        for (Pebble color : Pebble.values()) {
            this.addPebbleQuantity(color,
                    toAddPebbles.pebbles.getOrDefault(color,0));
        }
    }

    private void removePebbleQuantity(Pebble color, int quantity) {
        this.pebbles.put(color, this.pebbles.getOrDefault(color, 0) - quantity);
        this.size -= quantity;
    }

    public boolean removePebbles(PebbleCollection toRemovePebbles) {
        for (Pebble color : Pebble.values()) {
            if (this.pebbles.get(color) < toRemovePebbles.pebbles.get(color)) {
                return false;
            }
        }
        for (Pebble color : Pebble.values()) {
            this.removePebbleQuantity(color, toRemovePebbles.pebbles.get(color));
        }
        return true;
    }


    /**
     * Given a HashMap of pebbles, checks if this collection is a subset of the other collection, namely for each color,
     * this collection has less than the quantity of the color in the other collection.
     */
    public boolean isSubset(PebbleCollection otherCollection) {
        for (Pebble color : Pebble.values()) {
            if (this.pebbles.get(color) > otherCollection.pebbles.get(color)) {
                return false;
            }
        }
        return true;
    }
    public String walletToSortedString() {
        List<Character> s = new LinkedList<>();
        for (Pebble p: pebbles.keySet()) {
            for (int i = 0; i < this.pebbles.get(p); i++) {
                s.add(p.name().charAt(0));
            }
        }
        Collections.sort(s);
        StringBuilder sortedWalletString = new StringBuilder();
        for (Character c : s) {
            sortedWalletString.append(c);
        }
        return sortedWalletString.toString();

    }

    public boolean samePebbleCollection(PebbleCollection p) {
        for (Pebble color : Pebble.values()) {
            if (!Objects.equals(this.pebbles.get(color), p.pebbles.get(color))) {
                return false;
            }
        }
        return true;
    }

    // first compare the size of the wallet, and compare the sorted appended String
    public int compareWallet(PebbleCollection other) {
        if (this.pebblesLeft() == other.pebblesLeft()) {
            return this.walletToSortedString().compareTo(other.walletToSortedString());
        }
        return this.pebblesLeft() - other.pebblesLeft();
    }

    public String[] toArray() {
        List<String> inner = new ArrayList<>();

        for (Pebble color : Pebble.values()) {
            for (int i = 0; i < this.pebbles.getOrDefault(color, 0); i++) {
                inner.add(color.toString().toLowerCase());
            }
        }
        return inner.toArray(new String[0]);
    }

    // Assumption: this method is only called if we know there are pebbles remaining in this collection
    public PebbleCollection getRandom() {
        Random rand = new Random();
        Pebble randomColor = Pebble.values()[rand.nextInt(Pebble.values().length)];
        while(this.pebbles.get(randomColor) == 0) {
            randomColor = Pebble.values()[rand.nextInt(Pebble.values().length)];
        }
        Map<Pebble, Integer> map = new HashMap<>();
        map.put(randomColor, 1);
        return new PebbleCollection(map);
    }

    public JsonElement toJson() {
        Gson gson = new Gson();
        return gson.toJsonTree(this.toArray());
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof PebbleCollection otherPC)) {
            return false;
        }
        return this.pebbles.equals(otherPC.pebbles);
    }
}
