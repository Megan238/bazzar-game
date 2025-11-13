package org.example.Client;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.stream.JsonReader;
import org.example.Common.*;
import org.example.json.JsonUtil;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class XClients {

    public void run(String hostname, int port) {
        List<IPlayer> players = this.parsePlayersFromJSON();
        List<Thread> threads = new ArrayList<>();
        for (IPlayer player : players) {
            Client client = new Client();
            if (client.connect(hostname, port, player)) {
                Thread t = new Thread(client::run);
                threads.add(t);
                t.start();
            } else {
                throw new RuntimeException(player.name() + " was unable to connect to the server.");
            }
        }
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private List<IPlayer> parsePlayersFromJSON() {
        JsonReader reader = new JsonReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        JsonArray actors = new Gson().fromJson(reader, JsonArray.class);
        return JsonUtil.actorsToIPlayers(actors);
    }
}
