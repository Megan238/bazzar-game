package org.example.Common;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Table of Equations
 */
public class EquationTable {
    private final List<IEquation> equations;

    public EquationTable() {
        this.equations = new ArrayList<>();
        this.initializeStartingEquations();
    }

    public EquationTable(List<IEquation> equations) {
        this.equations = equations;
    }

    public List<IEquation> getEquationsCopy() {
        return new ArrayList<>(this.equations);
    }

    private void initializeStartingEquations() {
        for (int i = 0; i < 10; i += 1) {
            this.equations.add(new BidirectionalEquation());
        }
    }

    public boolean containsUnidirectional(UnidirectionalEquation ue) {
        List<UnidirectionalEquation> allRules = this.getRules();
        for (UnidirectionalEquation rule : allRules) {
            if (rule.sameEquation(ue)) {
                return true;
            }
        }
        return false;
    }

    private List<UnidirectionalEquation> getRules() {
        List<UnidirectionalEquation> res = new ArrayList<>();
        for (IEquation eq : this.equations) {
            res.addAll(eq.toRules());
        }
        return res;
    }

    public List<UnidirectionalEquation> filterEquations(PebbleCollection playerWallet, PebbleCollection bank) {
        List<UnidirectionalEquation> rules = new ArrayList<>();
        for (IEquation eq : equations) {
            PebbleCollection leftSide = eq.getLeftSideCopy();
            PebbleCollection rightSide = eq.getRightSideCopy();

            UnidirectionalEquation leftToRight = new UnidirectionalEquation(leftSide, rightSide);
            if (leftToRight.canUseEquation(playerWallet, bank)) {
                rules.add(leftToRight);
            }

            UnidirectionalEquation rightToLeft = new UnidirectionalEquation(rightSide, leftSide);
            if (rightToLeft.canUseEquation(playerWallet, bank)) {
                rules.add(rightToLeft);
            }
        }

        return rules;
    }

    // to check if this equationTable can be used, also will update bank and wallet,
    // if want to use this method to check if we can use all the equation table, pass in copy
    public boolean useEquationTable(PebbleCollection wallet, PebbleCollection bank) {
        for (IEquation e : this.equations) {
            if (!e.useThisEquation(wallet, bank)) {
                return false;
            }
        }
        return true;
    }


    public List<UnidirectionalEquation> getUnidirectionalEquation() {
        List<UnidirectionalEquation> list = new ArrayList<>();
        for (IEquation e : this.equations) {
            e.addIfUniDirectional(list);
        }
        return list;
    }

    /*
    A sequence of pebble exchanges P* is less than a sequence of pebble exchanges Q* if the first is shorter than the
    second or for some i in the range of the length of the two equally-long sequences,
    the 0-through (i-1)ith trade of P* are the same as in Q*, and the ith trade of P* is less than the ith trade of Q*.
     */
    public int compareExchange(EquationTable other) {
        List<UnidirectionalEquation> e1 = this.getUnidirectionalEquation();
        List<UnidirectionalEquation> e2 = other.getUnidirectionalEquation();
        if (e1.size() < e2.size()) {
            return -1;
        }
        if (e2.size() < e1.size()) {
            return 1;
        }

        for (int i = 0; i < e1.size(); i += 1) {
            if (e1.get(i).compareUni(e2.get(i)) < 0) {
                return -1;
            } else if (e1.get(i).compareUni(e2.get(i))  > 0) {
                return 1;
            }
        }

        return 0;
    }
    public JsonElement toJson() {
        JsonArray json = new JsonArray();
        for (IEquation e : this.equations) {
            json.add(e.toJson());
        }
        return json;
    }

}
