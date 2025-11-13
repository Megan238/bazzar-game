package org.example.json;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.stream.JsonReader;
import org.example.Common.Bonus;
import org.example.Common.EquationTable;
import org.example.Referee.GameState;
import org.example.Common.IEquation;
import org.example.Referee.Referee;

import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.List;

public class XGames {

    public Referee getReferee() {
        Gson gson = new Gson();
        JsonReader reader;
        try {
            reader = new JsonReader(new InputStreamReader(System.in, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }

        JsonArray actors = gson.fromJson(reader, JsonArray.class);
        List<List<List<String>>> equations = gson.fromJson(reader, List.class);
        GameStateJson gsj = gson.fromJson(reader, GameStateJson.class);
        GameState gs = JsonUtil.toGameState(gsj, JsonUtil.actorsToIPlayers(actors));
        List<IEquation> gameEquations = JsonUtil.toBidirectionalEquation(equations);

        return new Referee(gs, new EquationTable(gameEquations), Bonus.NONE);
    }

    public void printResults(List<List<String>> result) {
        Gson gson = new Gson();
        System.out.println(gson.toJson(result.get(0)));
        System.out.println(gson.toJson(result.get(1)));
    }
}
