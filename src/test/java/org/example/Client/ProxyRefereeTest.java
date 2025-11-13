package org.example.Client;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonPrimitive;
import org.example.Common.IPlayer;
import org.example.Example;
import org.example.Player.Player;
import org.example.Player.Strategy.MaxCardsStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

class ProxyRefereeTest {

    @Test
    void setupAndWin() throws IOException {
        JsonArray inputData1 = Example.constructJSONmessage("setup", Example.oneEquationEquationTable().toJson());
        JsonArray inputData2 = Example.constructJSONmessage("win", new JsonPrimitive(true));
        String inputData = inputData1+ inputData2.toString();
        InputStream input = new ByteArrayInputStream(inputData.getBytes());
        OutputStream output = new ByteArrayOutputStream();
        ProxyReferee pr = new ProxyReferee(input, output, new Player(new MaxCardsStrategy(), "adam"));
        pr.run();
        String expected = """
                "void"
                "void"
                """;
        assertEquals(expected, output.toString());
    }

    @Test
    void requestPebble() throws IOException {
        JsonArray inputData1 = Example.constructJSONmessage("setup", Example.oneEquationEquationTable().toJson());
        JsonArray inputData2 = Example.constructJSONmessage("request-pebble-or-trades"
                , Example.emptyWalletFullBankOneCard().toJson());
        JsonArray inputData3 = Example.constructJSONmessage("win", new JsonPrimitive(true));
        String inputData = inputData1+ inputData2.toString() + inputData3;
        InputStream input = new ByteArrayInputStream(inputData.getBytes());
        OutputStream output = new ByteArrayOutputStream();
        ProxyReferee pr = new ProxyReferee(input, output, new Player(new MaxCardsStrategy(), "adam"));
        pr.run();
        String expected = """
                "void"
                false
                "void"
                """;
        assertEquals(expected, output.toString());
    }

    @Test
    void requestExchange() throws IOException {
        JsonArray inputData1 = Example.constructJSONmessage("setup", Example.oneEquationEquationTable().toJson());
        JsonArray inputData2 = Example.constructJSONmessage("request-pebble-or-trades"
                , Example.twoRedThreeBlueWalletFullBankTwoCards().toJson());
        JsonArray inputData3 = Example.constructJSONmessage("win", new JsonPrimitive(true));
        String inputData = inputData1+ inputData2.toString() + inputData3;
        InputStream input = new ByteArrayInputStream(inputData.getBytes());
        OutputStream output = new ByteArrayOutputStream();
        ProxyReferee pr = new ProxyReferee(input, output, new Player(new MaxCardsStrategy(), "adam"));
        pr.run();
        String expected = """
                "void"
                [[["blue"],["red"]],[["blue"],["red"]],[["blue"],["red"]]]
                "void"
                """;
        assertEquals(expected, output.toString());
    }

    @Test
    void requestNoCards() throws IOException {
        JsonArray inputData1 = Example.constructJSONmessage("setup", Example.oneEquationEquationTable().toJson());
        JsonArray inputData2 = Example.constructJSONmessage("request-cards"
                , Example.twoRedThreeBlueWalletFullBankTwoCards().toJson());
        JsonArray inputData3 = Example.constructJSONmessage("win", new JsonPrimitive(true));
        String inputData = inputData1+ inputData2.toString() + inputData3;
        InputStream input = new ByteArrayInputStream(inputData.getBytes());
        OutputStream output = new ByteArrayOutputStream();
        ProxyReferee pr = new ProxyReferee(input, output, new Player(new MaxCardsStrategy(), "adam"));
        pr.run();
        String expected = """
                "void"
                []
                "void"
                """;
        assertEquals(expected, output.toString());
    }

    @Test
    void requestOneCard() throws IOException {
        JsonArray inputData1 = Example.constructJSONmessage("setup", Example.oneEquationEquationTable().toJson());
        JsonArray inputData2 = Example.constructJSONmessage("request-cards"
                , Example.fullWalletEmptyBankOneCard().toJson());
        JsonArray inputData3 = Example.constructJSONmessage("win", new JsonPrimitive(true));
        String inputData = inputData1+ inputData2.toString() + inputData3;
        InputStream input = new ByteArrayInputStream(inputData.getBytes());
        OutputStream output = new ByteArrayOutputStream();
        ProxyReferee pr = new ProxyReferee(input, output, new Player(new MaxCardsStrategy(), "adam"));
        pr.run();
        String expected = """
                "void"
                [{"face?":true,"pebbles":["red","red","red","red","red"]}]
                "void"
                """;
        assertEquals(expected, output.toString());
    }

}