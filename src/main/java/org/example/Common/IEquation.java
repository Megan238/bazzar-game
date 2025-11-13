package org.example.Common;

import java.util.List;

import com.google.gson.JsonElement;

public interface IEquation {
    boolean canUseEquation(PebbleCollection playerWallet, PebbleCollection bank);

    PebbleCollection getLeftSideCopy();

    PebbleCollection getRightSideCopy();

    String getSymbol();

    boolean useThisEquation(PebbleCollection wallet, PebbleCollection bank);

    String toString();

    void addIfUniDirectional(List<UnidirectionalEquation> list);

    JsonElement toJson();

    List<UnidirectionalEquation> toRules();

}
