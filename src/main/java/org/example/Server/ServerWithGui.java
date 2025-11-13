package org.example.Server;

import com.google.gson.Gson;
import javafx.application.Application;
import javafx.concurrent.Task;
import javafx.stage.Stage;
import org.example.Referee.Observer;
import org.example.Referee.Referee;

import java.util.List;
// run server with the observer gui on
public class ServerWithGui extends Application {

    private static Referee referee;

    public static void setReferee(Referee ref) {
        referee = ref;
    }

    @Override
    public void start(Stage stage) {
        Observer o = new Observer();
        referee.attach(o);
        stage.setScene(o.display());
        // Run referee.run() in a background task/thread
        new Thread(this.runBackgroundThread()).start();
        stage.show();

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
                System.out.println(new Gson().toJson(result));
            }
        };
    }
}
