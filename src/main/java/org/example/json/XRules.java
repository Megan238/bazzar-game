package org.example.json;
import org.example.Common.Action.Action;
import org.example.Common.Action.DoExchange;
import org.example.Common.*;
import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import org.example.Common.RuleBook;

import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.*;

public class XRules {

    public void run() {
        Gson gson = new Gson();
        JsonReader reader;
        try {
            reader = new JsonReader(new InputStreamReader(System.in, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
        List<List<List<String>>> equations = gson.fromJson(reader, List.class);
        List<List<List<String>>> rulesString = gson.fromJson(reader, List.class);
        TurnStateJson turn = gson.fromJson(reader, TurnStateJson.class);

        List<IEquation> eqs = JsonUtil.toBidirectionalEquation(equations);
        EquationTable table = new EquationTable(eqs);

        TurnState turnState = JsonUtil.toTurnState(turn);

        List<Action> rulesAction = new LinkedList<>();

        List<UnidirectionalEquation> rules = JsonUtil.toUnidirectionalEquation(rulesString);
        for (IEquation rule : rules) {
            rulesAction.add(new DoExchange((UnidirectionalEquation) rule));
        }

        if (!RuleBook.checkRandomPebbleOrExchangeValid(turnState, rulesAction, table)) {
            System.out.println(false);
        } else{
            PebbleCollection wallet = turnState.showPlayerWallet();
            PebbleCollection bank = turnState.getBankCopy();
            for (IEquation rule : rules) {
                rule.useThisEquation(wallet, bank);
            }
            System.out.println(wallet.toJson());
            System.out.println(bank.toJson());
        }
    }


}

