package org.example.Client;

import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import org.example.Common.*;
import org.example.Common.Action.Action;
import org.example.json.JsonUtil;
import org.example.json.TurnStateJson;

import java.io.*;
import java.util.List;

// Represents referee which gets/sends JSON messages from/to the server and converts it into actual java objects
// which then the underlying player uses to make moves
public class ProxyReferee {
    private final IPlayer player;
    private final JsonReader jsonReader;
    private final PrintWriter writer;
    private final Gson gson;
    private boolean isGameOver;

    public ProxyReferee(InputStream input, OutputStream output, IPlayer player)  {
        this.player = player;
        this.jsonReader = new JsonReader(new BufferedReader(new InputStreamReader(input)));
        this.writer = new PrintWriter(output, true);
        this.gson = new Gson();
        this.isGameOver = false;
    }

    // Sends the name of the player
    public void sendName() {
        this.writer.println(gson.toJson(player.name()));
    }

    // Runs this proxy referee which keeps on listening to messages from the server
    public void run() {
        while (!this.isGameOver) {
            JsonElement jsonElement = JsonParser.parseReader(this.jsonReader);
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            delegateMessage(jsonArray);
        }
    }

    // Sends a message to the server
    private void sendMessage(JsonElement jsonElement) {
        if (writer.checkError()) {
            throw new RuntimeException();
        }
        this.writer.println(jsonElement);
    }

    // Takes in a JSON message and delegates it to right player API method
    private void delegateMessage(JsonArray message) {
        try {
            MethodName methodName = MethodName.fromString(message.get(0).getAsString());
            JsonArray arguments = message.get(1).getAsJsonArray();
            switch (methodName) {
                case SETUP -> this.setup(arguments);
                case REQUEST_PEBBLE_OR_TRADES -> this.requestPebbleOrTrades(arguments);
                case REQUEST_CARDS -> this.requestCards(arguments);
                case WIN -> this.win(arguments);
            }
        } catch (JsonSyntaxException | JsonIOException | IllegalStateException | ClassCastException e) {
            System.err.println("Malformed JSON from Server: " + e.getMessage());
        }
    }

    // Takes in the equation table as JSON and converts it into an equation table object and calls setup on the player
    private void setup(JsonArray equationsJsonMessage) {
        List<List<List<String>>> equations = this.gson.fromJson(equationsJsonMessage.get(0), List.class);
        List<IEquation> gameEquations = JsonUtil.toBidirectionalEquation(equations);
        this.player.setup(new EquationTable(gameEquations));
        this.sendMessage(gson.toJsonTree("void"));
    }


    // Takes in the win message as JSON and converts it into a boolean and calls win on the player
    private void win(JsonArray winJsonMessage) {
        this.player.win(winJsonMessage.get(0).getAsBoolean());
        this.isGameOver = true;
        this.sendMessage(gson.toJsonTree("void"));
    }

    // Takes in the turn state as JSON and converts it into a turn state object and calls requestPebbleOrTrades on the player
    private void requestPebbleOrTrades(JsonArray turnStateJsonMessage) {
        TurnStateJson turnStateJson = this.gson.fromJson(turnStateJsonMessage.get(0), TurnStateJson.class);
        TurnState turnState = JsonUtil.toTurnState(turnStateJson);
        List<Action> actions = this.player.requestPebbleOrTrades(turnState);
        if (!actions.isEmpty() && actions.get(0).isRandomPebble()) {
            // If player wants to draw a random pebble
            this.sendMessage(new JsonPrimitive(false));
        } else {
            // If player wants to do exchanges
            JsonArray array = new JsonArray();
            for (Action action : actions) {
                array.add(action.toJson());
            }
            this.sendMessage(array);
        }
    }

    // Takes in the turn state as JSON and converts it into a turn state object and calls requestCards on the player
    private void requestCards(JsonArray turnStateJsonMessage) {
        TurnStateJson turnStateJson = gson.fromJson(turnStateJsonMessage.get(0), TurnStateJson.class);
        TurnState turnState = JsonUtil.toTurnState(turnStateJson);
        List<Action> actions = this.player.requestCards(turnState);
        JsonArray array = new JsonArray();
        for (Action action : actions) {
            array.add(action.toJson());
        }
        this.sendMessage(array);
    }


}
