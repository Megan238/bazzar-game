package org.example.json;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import org.example.Common.*;
import org.example.Referee.GameState;

import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.*;
import java.util.stream.Collectors;

public class Xeq {
    List<List<List<String>>> equationsArray;
    List<String> walletArray = new ArrayList<>();
    List<String> bankArray = new ArrayList<>();

    // given a list of colors, return a pebble map
    public void run() {
        Gson gson = new Gson();
        JsonReader reader;
        try {
            reader = new JsonReader(new InputStreamReader(System.in, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }

        this.equationsArray = gson.fromJson(reader, List.class);
        this.walletArray = gson.fromJson(reader, List.class);
        this.bankArray = gson.fromJson(reader, List.class);

        List<UnidirectionalEquation> res = this.getFilteredList();
        List<String> stringList = res.stream().map(UnidirectionalEquation::toString).collect(Collectors.toList());
        System.out.println("[" + String.join(",", stringList) + "]");
    }

    private List<UnidirectionalEquation> getFilteredList() {
        List<IEquation> be = new ArrayList<>();
        for (List<List<String>> equation : equationsArray) {
            PebbleCollection leftSideMap = JsonUtil.constructPebbleCollection(equation.get(0).toArray(new String[0]));
            PebbleCollection rightSideMap = JsonUtil.constructPebbleCollection(equation.get(1).toArray(new String[0]));
            be.add(new BidirectionalEquation(leftSideMap, rightSideMap));
        }

        PebbleCollection walletMap = JsonUtil.constructPebbleCollection(walletArray.toArray(new String[0]));
        PebbleCollection bankMap = JsonUtil.constructPebbleCollection(bankArray.toArray(new String[0]));

        GameState b = new GameState(new ArrayList<>());
        b.addPebblesToBank(new PebbleCollection(bankMap.getPebblesMapCopy()));
        EquationTable et = new EquationTable(be);
        return et.filterEquations(walletMap, bankMap);
    }
}
