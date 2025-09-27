package com.mycompany.finalprojectgame;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class SecondaryController {

    @FXML
    private ImageView winGifView;
    
    @FXML
    private ImageView winnerGifView;

    private static boolean isWin = true; // by default assume win

    // This method will be called from PrimaryController to set the result
    public static void setGameResult(boolean win) {
        isWin = win;
    }

    @FXML
    public void initialize() {
        if (isWin) {
            // If player won
            Image winGif = new Image(getClass().getResourceAsStream("win.gif"));
            Image winGif1 = new Image(getClass().getResourceAsStream("winner.gif"));
            winGifView.setImage(winGif);
            winnerGifView.setImage(winGif1);
        } else {
            // If player lost
            Image loseGif = new Image(getClass().getResourceAsStream("lost.gif"));
            Image loseGif1 = new Image(getClass().getResourceAsStream("lost1.gif"));
            winGifView.setImage(loseGif);
            winnerGifView.setImage(loseGif1); // hide the second ImageView
        }
    }

    @FXML
    public void handlePlayAgain() {
        try {
            App.setRoot("primary");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}