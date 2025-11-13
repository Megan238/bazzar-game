package org.example.Server;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        int port = Integer.parseInt(args[0]);
        boolean show = false;
        if (args.length > 1) {
            show = args[1].equals("--show");
        }

        XServer.run(port, show);
        System.exit(0);
    }
}
