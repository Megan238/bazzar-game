package org.example.Referee;

import javafx.scene.Scene;
import org.example.Common.EquationTable;
import org.example.view.EquationTableRenderer;
import org.example.view.GameStateRenderer;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

// This class serves as a bridge between the game logic and the GUI, enabling the visual
// representation of game states and results for user interaction.
public class Observer implements IObserver {
    ObserverGUI gui;
    int currentIndex = 0;
    private final String srcPath = "Tmp/";
    private final String equationTablePath = srcPath + "EquationTable.png";

    // Constructs an Observer with a GUI component, specifying the directory for storing temporary files.
    public Observer() {
        this.gui = new ObserverGUI(srcPath, equationTablePath);
    }

    // Renders the given equation table to an image file, which can be displayed by the GUI.
    public void setEquationTable(EquationTable equationTable){
        int pebbleDiameter = 15;
        EquationTableRenderer.renderImageFile(equationTable, 15, equationTablePath);
    }

    // Stores the current game state by rendering it to an image file and updating the GUI with its JSON representation.
    public void storeState(GameState gameState) {
        GameStateRenderer.renderImageFile(gameState, srcPath + currentIndex + ".png");
        currentIndex++;
        String gameStateJson = gameState.toJson().toString();
        this.gui.update(gameStateJson);
    }

    // Provides the GUI scene for display.
    public Scene display() {
        return gui.showGUI();
    }

    // Handles end-of-game actions by saving the game results to a text file in the temporary directory.
    public void gameOver(List<List<String>> result) {
        try {
            FileWriter fileWriter = new FileWriter(srcPath + "result.txt");
            fileWriter.write(result.toString());
            fileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
