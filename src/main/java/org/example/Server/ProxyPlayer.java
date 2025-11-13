package org.example.Server;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import org.example.Common.*;
import org.example.Common.Action.Action;
import org.example.Common.Action.BuyCard;
import org.example.Common.Action.DoExchange;
import org.example.Common.Action.RandomPebble;
import org.example.json.CardJson;
import org.example.json.JsonUtil;

import java.io.*;
import java.lang.reflect.Type;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

// Represents a class that implements the player API which the Referee can call on
// Handles sending/receiving JSON messages to/from the given client connection and converts it into java objects
// which the referee can actually use
public class ProxyPlayer implements IPlayer {
    private final String name;
    private final PrintWriter writer;
    private final JsonReader jsonReader;
    private final Gson gson;

    public ProxyPlayer(InputStream input, OutputStream output, String name) {
        this.jsonReader = new JsonReader(new BufferedReader(new InputStreamReader(input)));
        this.writer = new PrintWriter(output, true);
        this.name = name;
        this.gson = new Gson();
    }

    // Formats the given methodName and arguments into a JSON message that follows the spec and sends it to the client
    private void sendMessage(MethodName methodName, JsonArray arguments)  {
        if (writer.checkError()) {
            throw new RuntimeException();
        }
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(methodName.toString());
        jsonArray.add(arguments);
        this.writer.println(jsonArray);
    }

    private List<Action> receivePebblesOrTrades() {
        List<Action> actions = new ArrayList<>();
        JsonElement jsonElement = JsonParser.parseReader(jsonReader);
        if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isBoolean() &&
                !jsonElement.getAsBoolean()) {
            actions.add(new RandomPebble());
        } else {
            Type type = new TypeToken<List<List<List<String>>>>(){}.getType();
            List<List<List<String>>> exchangesJson = this.gson.fromJson(jsonElement, type);
            List<UnidirectionalEquation> exchanges = JsonUtil.toUnidirectionalEquation(exchangesJson);
            for (UnidirectionalEquation exchange : exchanges) {
                actions.add(new DoExchange(exchange));
            }
        }
        return actions;
    }

    private List<Action> receiveCards() {
        List<Action> actions = new ArrayList<>();
        Type listType = new TypeToken<List<CardJson>>(){}.getType();
        List<CardJson> cardsJson = this.gson.fromJson(jsonReader, listType);
        List<Card> cards = JsonUtil.toListCard(cardsJson);
        for (Card card : cards) {
            actions.add(new BuyCard(card));
        }
        return actions;
    }

    private void receiveVoid() {
        String response = this.gson.fromJson(jsonReader, String.class);
        if (!response.equals("void")) {
            throw new RuntimeException("Didn't receive \"void\"");
        }
    }

    @Override
    public String name() {
        return this.name;
    }

    // start the writer and reader also sent setup equation
    @Override
    public void setup(EquationTable equations) {
        try {
            JsonArray arguments = new JsonArray();
            arguments.add(equations.toJson());
            this.sendMessage(MethodName.SETUP, arguments);
            this.receiveVoid();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Action> requestPebbleOrTrades(TurnState turnState) {
        try {
            JsonArray arguments = new JsonArray();
            arguments.add(turnState.toJson());
            this.sendMessage(MethodName.REQUEST_PEBBLE_OR_TRADES, arguments);
            return this.receivePebblesOrTrades();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Action> requestCards(TurnState turnState) {
        try {
            JsonArray arguments = new JsonArray();
            arguments.add(turnState.toJson());
            this.sendMessage(MethodName.REQUEST_CARDS, arguments);
            return this.receiveCards();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void win(boolean win) {
        try {
            JsonArray arguments = new JsonArray();
            arguments.add(new JsonPrimitive(win));
            this.sendMessage(MethodName.WIN, arguments);
            this.receiveVoid();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
