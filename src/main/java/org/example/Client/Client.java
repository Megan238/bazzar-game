package org.example.Client;

import org.example.Common.IPlayer;

import java.io.IOException;
import java.net.Socket;

// Represents a class which connects to a server given its hostname and port as arguments and then runs the proxy referee with the given player.
public class Client {
    private final int ATTEMPTS = 17;
    private ProxyReferee proxyReferee;
    private Socket server;

    // connects this Client to the given hostname and port and create a proxy referee from that connection.
    // return true if successfully connected and false otherwise
    public boolean connect(String hostname, int port, IPlayer player) {
        for (int i = 0; i < this.ATTEMPTS; i ++) {
            try {
                server = new Socket(hostname, port);
                this.proxyReferee = new ProxyReferee(server.getInputStream(),server.getOutputStream(), player);
                this.proxyReferee.sendName();
                return true;
            } catch (IOException e) {}
        }
        return false;
    }

    // runs the proxy referee and should only be called if connect returned true.
    public void run() {
       this.proxyReferee.run();
       try {
           this.server.close();
       } catch (IOException e) {}
    }
}
