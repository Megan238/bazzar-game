package org.example.Server;

import com.google.gson.Gson;
import com.google.gson.Strictness;
import com.google.gson.stream.JsonReader;
import org.example.Common.*;
import org.example.Player.Player;
import org.example.Referee.GameState;
import org.example.Referee.Referee;
import org.example.json.GameStateJson;
import org.example.json.JsonUtil;

import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;


public class XServer {

    public static void run(int port, boolean show) throws IOException {
        Server server = new Server();
        List<IPlayer> players = server.openServer(port);
        Referee referee = parseRefereeFromJSON(players);
        if (players.size() < GameConstants.MIN_PLAYERS) {
            System.out.println("[[],[]]");
        } else {
            Server.runReferee(referee, show);
        }
        server.cleanup();
    }
    private static Referee parseRefereeFromJSON(List<IPlayer> players) throws IOException {
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new InputStreamReader(System.in, "UTF-8"));
        List<List<List<String>>> equations = gson.fromJson(reader, List.class);
        GameStateJson gsj = gson.fromJson(reader, GameStateJson.class);
        reader.setStrictness(Strictness.LENIENT);
        String bonusString = "NONE";
        if (reader.hasNext()) {
            bonusString = reader.nextString();
        }
        Bonus bonus = Bonus.fromString(bonusString);
        GameState gs = JsonUtil.toGameState(gsj, players);
        List<IEquation> gameEquations = JsonUtil.toBidirectionalEquation(equations);
        return new Referee(gs, new EquationTable(gameEquations), bonus);
    }
}
