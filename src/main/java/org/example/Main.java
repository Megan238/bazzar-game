package org.example;

import org.example.Common.Pebble;
import org.example.Referee.Referee;
import org.example.json.XGames;

import javafx.application.Application;

import static java.lang.System.exit;

public class Main {
    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--show")) {
           Application.launch(ApplicationWithGui.class, args);
        } else {
            XGames xgames = new XGames();
            Referee referee = xgames.getReferee();
            xgames.printResults(referee.run());
            exit(0);
        }
    }

}

