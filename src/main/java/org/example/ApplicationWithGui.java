package org.example;

import com.google.gson.Gson;
import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.stage.Stage;
import org.example.Referee.Observer;
import org.example.Referee.Referee;
import org.example.json.XGames;

import java.util.List;

public class ApplicationWithGui extends Application {
    Referee referee;
    @Override
    public void start(Stage primaryStage) {
        XGames xgames = new XGames();
        referee = xgames.getReferee();
        Observer observerWithGUI = new Observer();
        referee.attach(observerWithGUI);
        primaryStage.setScene(observerWithGUI.display());
        new Thread(this.runBackgroundThread()).start();
        primaryStage.show();
    }

    // run a parallel thread for run
    private Task<List<List<String>>> runBackgroundThread() {
        return new Task<>() {
            @Override
            protected List<List<String>> call() {
                return referee.run();
            }
            @Override
            protected void succeeded() {
                super.succeeded();
                List<List<String>> result = getValue();
                System.out.println(new Gson().toJson(result.get(0)));
                System.out.println(new Gson().toJson(result.get(1)));
            }
        };
    }

}
