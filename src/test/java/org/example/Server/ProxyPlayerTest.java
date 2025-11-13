package org.example.Server;

import org.example.Example;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.*;

class ProxyPlayerTest {

    @Test
    void name() {
        String inputData = "";
        InputStream input = new ByteArrayInputStream(inputData.getBytes());
        OutputStream output = new ByteArrayOutputStream();
        ProxyPlayer pp = new ProxyPlayer(input, output, "adam");
        assertEquals("adam", pp.name());
    }

    @Test
    void setup() {
        String inputData = """
                "void"
                """;
        InputStream input = new ByteArrayInputStream(inputData.getBytes());
        OutputStream output = new ByteArrayOutputStream();
        ProxyPlayer pp = new ProxyPlayer(input, output, "adam");
        pp.setup(Example.oneEquationEquationTable());
        String expected = """
                [\"setup\",[[[[\"red\"],[\"blue\"]]]]]
                """;
        assertEquals(expected, output.toString());
    }

    @Test
    void requestPebbleOrTrades() {
        String inputData = """
                false
                """;
        InputStream input = new ByteArrayInputStream(inputData.getBytes());
        OutputStream output = new ByteArrayOutputStream();
        ProxyPlayer pp = new ProxyPlayer(input, output, "adam");
        pp.requestPebbleOrTrades(Example.emptyWalletEmptyBankOneCard());
        String expected = """
                ["request-pebble-or-trades",[{"bank":[],"cards":[{"face?":true,"pebbles":["red","red","red","red","red"]}],"active":{"cards":[],"score":0,"wallet":[]},"scores":[]}]]
                """;
        assertEquals(expected, output.toString());
    }

    @Test
    void requestCards() {
        String inputData = """
                []
                """;
        InputStream input = new ByteArrayInputStream(inputData.getBytes());
        OutputStream output = new ByteArrayOutputStream();
        ProxyPlayer pp = new ProxyPlayer(input, output, "adam");
        pp.requestCards(Example.emptyWalletEmptyBankOneCard());
        String expected = """
                ["request-cards",[{"bank":[],"cards":[{"face?":true,"pebbles":["red","red","red","red","red"]}],"active":{"cards":[],"score":0,"wallet":[]},"scores":[]}]]
                """;
        assertEquals(expected, output.toString());
    }

    @Test
    void win() {
        String inputData = """
                "void"
                """;
        InputStream input = new ByteArrayInputStream(inputData.getBytes());
        OutputStream output = new ByteArrayOutputStream();
        ProxyPlayer pp = new ProxyPlayer(input, output, "adam");
        pp.win(true);
        String expected = """
                ["win",[true]]
                """;
        assertEquals(expected, output.toString());
    }

    @Test
    void lose() {
        String inputData = """
                "void"
                """;
        InputStream input = new ByteArrayInputStream(inputData.getBytes());
        OutputStream output = new ByteArrayOutputStream();
        ProxyPlayer pp = new ProxyPlayer(input, output, "adam");
        pp.win(false);
        String expected = """
                ["win",[false]]
                """;
        assertEquals(expected, output.toString());
    }
}