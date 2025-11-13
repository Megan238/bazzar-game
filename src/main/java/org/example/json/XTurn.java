package org.example.json;

import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import org.example.Referee.GameState;
import org.example.Common.TurnState;

import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;

public class XTurn {

    public void run() {
        Gson gson = new Gson();
        JsonReader reader;
        try {
            reader = new JsonReader(new InputStreamReader(System.in, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }

        GameStateJson gsj = gson.fromJson(reader, GameStateJson.class);


        GameState gs = JsonUtil.toGameStateWithoutActor(gsj);
        TurnState ts = gs.getTurnState();

        System.out.println(ts.toJson());
    }

}
