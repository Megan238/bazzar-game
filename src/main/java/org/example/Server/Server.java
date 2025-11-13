package org.example.Server;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.gson.Gson;
import com.google.gson.stream.JsonReader;
import javafx.application.Application;
import javafx.util.Pair;
import org.example.Common.GameConstants;
import org.example.Common.IPlayer;
import org.example.Referee.Referee;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;


// Represents a class that accepts connections and creates a Referee that runs a game once the conditions have been met
public class Server  {
    private final List<Pair<Socket, String>> socketsAndNames;

    public Server() {
        this.socketsAndNames = new ArrayList<>();
    }

    // this will open the server and wait for players to join and returns them back as a list of PlayerAPIs
    public List<IPlayer> openServer(int port) throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            for (int i = 0; i < GameConstants.SERVER_NUM_WAITING_PERIODS; i++) {
                ListeningExecutorService executor = MoreExecutors.listeningDecorator(Executors.newSingleThreadExecutor());
                ListenableFuture<Void> future = executor.submit(() -> {
                    acceptPlayers(serverSocket);
                    return null;
                });
                try {
                    future.get(GameConstants.SERVER_WAITING_PERIOD_DURATION_IN_SECONDS, TimeUnit.SECONDS);
                } catch (TimeoutException | InterruptedException | ExecutionException e) {

                }
                if (this.socketsAndNames.size() >= GameConstants.MIN_PLAYERS) {
                    break;
                }
            }
        }
        return this.toPlayers();
    }

    // Keeps on listening for connections on the given serverSocket and once a client connects, if a valid name is given
    // within timeoutForClientNameInSeconds, it adds this client as a player to the given players list
    private void acceptPlayers(ServerSocket serverSocket) throws IOException {
        while (this.socketsAndNames.size() < GameConstants.MAX_PLAYERS) {
            Socket client = serverSocket.accept();
            try {
                client.setSoTimeout(GameConstants.SERVER_CLIENT_NAME_TIMEOUT_IN_SECONDS * 1000);
                String name = new JsonReader(new InputStreamReader(client.getInputStream())).nextString();
                if (validName(name)) {
                    this.socketsAndNames.add(new Pair<>(client, name));
                } else {
                    client.close();
                }
            } catch (IOException e) {
                client.close();
            }
        }
    }

    // check if the client passing a valid name
    private boolean validName(String name) {
        return name.matches("^[a-zA-Z0-9]+$") && name.length() <= 20
                && !this.socketsAndNames.stream().map(Pair::getValue).toList().contains(name);
    }

    // returns a list of players which represent the list of socket and name pairs
    private List<IPlayer> toPlayers() throws IOException {
        List<IPlayer> players = new ArrayList<>();
        for (Pair<Socket, String> socketAndName : this.socketsAndNames) {
            Socket client = socketAndName.getKey();
            String name = socketAndName.getValue();
            try {
                InputStream inputStream = client.getInputStream();
                OutputStream outputStream = client.getOutputStream();
                players.add(new ProxyPlayer(inputStream, outputStream, name));
            } catch (IOException e) {
                client.close();
            }
        }
        return players;
    }

    // Runs the given referee
    public static void runReferee(Referee referee, boolean show) {
        if (show) {
            ServerWithGui.setReferee(referee);
            Application.launch(ServerWithGui.class);
        } else {
            List<List<String>> result = referee.run();
            System.out.println(new Gson().toJson(result));
        }
    }

    // close all the sockets
    public void cleanup() {
        for (Socket socket : socketsAndNames.stream().map(Pair::getKey).toList()) {
            try {
                socket.close();
            } catch (Exception e) {
            }
        }
        this.socketsAndNames.clear();
    }

}
