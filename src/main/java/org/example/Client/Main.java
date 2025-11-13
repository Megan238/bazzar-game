package org.example.Client;

public class Main {
    public static void main(String[] args) {
        String hostname = "localhost";
        int port = Integer.parseInt(args[0]);
        XClients xclients = new XClients();
        xclients.run(hostname, port);
    }
}
