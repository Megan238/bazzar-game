package org.example.json;

import com.google.gson.annotations.SerializedName;

public class CardJson {
    @SerializedName("face?")
    private boolean face;
    public String[] pebbles;

    public CardJson(String[] pebbles, boolean face) {
        this.pebbles = pebbles;
        this.face = face;
    }

    public boolean isFace() {
        return face;
    }

    public void setFace(boolean face) {
        this.face = face;
    }
}
