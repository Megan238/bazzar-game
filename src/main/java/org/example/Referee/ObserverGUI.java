package org.example.Referee;


import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Button;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

//  ObserverGUI is a graphical user interface class for displaying the game's
// current state and equation table
public class ObserverGUI {
    private ImageView currentGameStateView;
    private ImageView equationTableView;
    private final Button nextButton = new Button("Next");
    private final Button previousButton = new Button("Previous");
    private final Button saveButton = new Button("Save");
    private final TextField saveFileName = new TextField();
    private final String srcPath;
    private final String equationTablePath;
    private int index = 0;
    private int maxIndex = -1;
    private final List<String> gameStateJsons = new ArrayList<>();
    private final BooleanProperty hasNextState= new SimpleBooleanProperty(false);
    private final BooleanProperty hasPreviousState= new SimpleBooleanProperty(false);

    public ObserverGUI(String srcPath, String equationTablePath) {
        this.srcPath = srcPath;
        this.equationTablePath = equationTablePath;
        this.setButtons();
    }

    private Image loadImageFromFile(String path) {
        Image img;
        try {
            img = new Image(new FileInputStream(path));
        } catch (FileNotFoundException e) {
            img = new WritableImage(500, 500);
        }
        return img;
    }

    private void setButtons() {
        nextButton.setOnAction(event -> handleNextClick());
        previousButton.setOnAction(event -> handlePrevClick());
        saveButton.setOnAction(event -> {
            try {
                handleSaveClick();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        nextButton.disableProperty().bind(this.hasNextState.not());
        previousButton.disableProperty().bind(this.hasPreviousState.not());
        saveButton.disableProperty().bind(saveFileName.textProperty().isEmpty());
    }

    // Updates the game state by adding a new game state JSON to the list
    public void update(String newGameStateJson) {
        this.maxIndex++;
        if (maxIndex > 0) this.hasNextState.set(true);
        this.gameStateJsons.add(newGameStateJson);
    }

    private void handleNextClick() {
        index++;
        Image img = this.loadImageFromFile(srcPath+index+".png");
        if (index == maxIndex) {
            this.hasNextState.set(false);
        }
        this.hasPreviousState.set(true);
        this.currentGameStateView.setImage(img);
    }

    private void handlePrevClick() {
        index--;
        Image img = this.loadImageFromFile(srcPath+index+".png");
        if (index <= 0) {
            this.hasPreviousState.set(false);
        }
        this.hasNextState.set(true);
        this.currentGameStateView.setImage(img);
    }

    private void handleSaveClick() throws IOException {
        FileWriter fileWriter = new FileWriter(saveFileName.getText());
        fileWriter.write(this.gameStateJsons.get(index));
        fileWriter.close();
    }

    public Scene showGUI() {
        HBox buttons = new HBox();
        buttons.setSpacing(10);
        buttons.getChildren().addAll(previousButton, nextButton, saveButton, saveFileName);
        VBox root = new VBox();
        StackPane image = new StackPane();
        this.currentGameStateView = new ImageView(this.loadImageFromFile(srcPath+index+".png"));
        this.equationTableView = new ImageView(this.loadImageFromFile(equationTablePath));
        StackPane.setAlignment(currentGameStateView, Pos.TOP_LEFT);
        image.getChildren().add(currentGameStateView);
        StackPane.setAlignment(equationTableView, Pos.TOP_RIGHT);
        image.getChildren().add(equationTableView);
        root.getChildren().addAll(image, buttons);
        return new Scene(root);
    }

}
