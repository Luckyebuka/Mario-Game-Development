package com.mycompany.finalprojectgame;

import java.io.IOException;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import java.net.URL;
import java.util.ResourceBundle;

public class PrimaryController implements Initializable {

    @FXML
    private GridPane gameGrid;

    int currentLevel = 0;

    private final char[][] level1 = {
        {'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W'},
        {'W', 'M', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '?', 'W', '?', 'W'},
        {'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'B', 'W', 'W', 'W', 'W', ' ', 'W'},
        {'W', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'B', ' ', 'W'},
        {'W', ' ', 'W', ' ', 'W', 'W', 'W', 'W', 'W', 'W', 'W', ' ', 'W', ' ', 'W'},
        {'W', ' ', 'W', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'W', ' ', 'W', ' ', 'W'},
        {'W', ' ', 'W', ' ', 'X', ' ', 'W', 'W', 'W', ' ', 'W', ' ', 'W', ' ', 'W'},
        {'W', ' ', 'W', ' ', 'W', ' ', 'B', 'D', 'W', ' ', 'W', ' ', 'W', ' ', 'W'},
        {'W', ' ', 'W', ' ', 'W', ' ', 'W', 'W', 'W', ' ', 'W', ' ', 'W', ' ', 'W'},
        {'W', ' ', 'W', ' ', 'W', ' ', ' ', ' ', ' ', ' ', 'W', ' ', 'W', ' ', 'W'},
        {'W', ' ', 'W', ' ', 'W', ' ', 'W', 'W', 'W', ' ', 'W', ' ', 'W', ' ', 'W'},
        {'W', '?', 'W', ' ', ' ', 'W', ' ', ' ', ' ', ' ', 'W', ' ', 'W', ' ', 'W'},
        {'W', ' ', 'W', 'W', ' ', 'W', ' ', ' ', 'W', 'W', 'W', ' ', 'W', ' ', 'W'},
        {'W', ' ', ' ', ' ', ' ', 'W', ' ', ' ', ' ', ' ', ' ', ' ', 'W', 'L', 'W'},
        {'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W'}
    };

    private final char[][] level2 = {
        {'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W'},
        {'W', 'M', ' ', ' ', ' ', 'W', ' ', ' ', ' ', '?', ' ', 'W', ' ', ' ', 'W'},
        {'W', ' ', 'W', 'W', ' ', 'W', 'W', ' ', 'W', 'W', ' ', 'W', ' ', ' ', 'W'},
        {'W', ' ', ' ', ' ', ' ', 'B', ' ', ' ', ' ', ' ', ' ', ' ', 'D', ' ', 'W'},
        {'W', 'W', 'W', ' ', 'W', ' ', ' ', 'B', ' ', 'W', 'W', 'W', ' ', ' ', 'W'},
        {'W', ' ', ' ', ' ', ' ', 'W', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'W'},
        {'W', ' ', 'W', 'W', 'W', ' ', 'W', 'W', 'W', ' ', 'W', 'W', ' ', 'W', 'W'},
        {'W', ' ', ' ', ' ', ' ', 'X', ' ', 'L', ' ', ' ', ' ', ' ', ' ', ' ', 'W'},
        {'W', 'W', 'W', 'L', 'W', 'W', ' ', 'W', 'W', 'W', ' ', 'W', 'W', 'W', 'W'},
        {'W', ' ', ' ', ' ', 'W', ' ', ' ', ' ', ' ', 'W', ' ', ' ', ' ', ' ', 'W'},
        {'W', ' ', 'W', 'W', 'W', ' ', 'W', 'W', 'W', ' ', 'W', 'W', ' ', 'W', 'W'},
        {'W', ' ', 'W', ' ', ' ', ' ', 'W', ' ', ' ', ' ', 'W', ' ', ' ', ' ', 'W'},
        {'W', ' ', 'W', ' ', 'W', 'W', 'W', ' ', 'X', 'W', 'W', ' ', 'W', ' ', 'W'},
        {'W', ' ', '?', ' ', ' ', ' ', 'B', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'W'},
        {'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W'}
    };
    private final char[][] level3 = {
        {'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W'},
        {'W', 'M', ' ', ' ', 'W', ' ', ' ', ' ', ' ', ' ', ' ', 'X', ' ', '?', 'W'},
        {'W', ' ', 'W', 'W', 'W', ' ', 'W', 'W', 'W', ' ', 'W', 'W', ' ', 'W', 'W'},
        {'W', ' ', ' ', ' ', 'B', ' ', ' ', ' ', 'W', ' ', 'B', ' ', ' ', ' ', 'W'},
        {'W', 'W', 'W', ' ', 'W', 'W', 'W', ' ', 'W', ' ', 'W', 'W', 'W', ' ', 'W'},
        {'W', ' ', ' ', ' ', 'W', ' ', ' ', ' ', 'W', ' ', ' ', ' ', 'W', ' ', 'W'},
        {'W', ' ', 'W', 'W', 'W', ' ', 'W', 'W', 'W', 'W', 'W', ' ', 'W', ' ', 'W'},
        {'W', ' ', ' ', ' ', ' ', ' ', ' ', '?', ' ', ' ', ' ', ' ', ' ', ' ', 'W'},
        {'W', 'W', 'W', ' ', 'W', 'W', 'W', 'W', 'W', ' ', 'W', 'W', 'W', 'W', 'W'},
        {'W', ' ', ' ', ' ', 'W', ' ', ' ', ' ', 'W', ' ', ' ', ' ', 'W', ' ', 'W'},
        {'W', ' ', 'W', 'W', 'W', ' ', 'W', 'W', 'W', 'X', 'W', ' ', 'W', ' ', 'W'},
        {'W', ' ', 'W', ' ', ' ', ' ', 'W', ' ', ' ', ' ', 'W', ' ', 'W', ' ', 'W'},
        {'W', ' ', 'W', ' ', 'W', 'W', 'W', ' ', 'W', 'W', 'W', ' ', 'W', ' ', 'W'},
        {'W', 'D', ' ', ' ', ' ', ' ', 'B', ' ', ' ', ' ', ' ', ' ', 'L', ' ', 'W'},
        {'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W'}
    };
    private final char[][] level4 = {
        {'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W'},
        {'W', ' ', ' ', ' ', 'W', ' ', '?', ' ', 'W', ' ', 'X', ' ', ' ', ' ', 'W'},
        {'W', ' ', 'W', 'W', 'W', ' ', 'W', ' ', 'W', ' ', 'W', 'W', 'W', ' ', 'W'},
        {'W', ' ', ' ', ' ', 'B', ' ', 'W', ' ', ' ', ' ', ' ', ' ', 'W', ' ', 'W'},
        {'W', 'W', 'W', ' ', 'W', 'W', 'W', 'W', 'W', 'L', 'W', 'W', 'W', ' ', 'W'},
        {'W', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'W', ' ', ' ', ' ', ' ', ' ', 'W'},
        {'W', ' ', 'X', 'W', 'W', 'W', 'W', ' ', 'W', 'W', 'W', 'W', 'W', ' ', 'W'},
        {'W', ' ', 'W', ' ', ' ', ' ', 'W', ' ', ' ', ' ', ' ', ' ', 'W', ' ', 'W'},
        {'W', ' ', 'W', ' ', 'W', ' ', 'W', 'W', 'W', 'W', 'W', ' ', 'W', ' ', 'W'},
        {'W', 'M', ' ', ' ', 'W', ' ', ' ', ' ', ' ', ' ', 'W', ' ', ' ', ' ', 'W'},
        {'W', 'W', 'W', ' ', 'W', 'W', 'W', 'W', 'W', ' ', 'W', 'W', 'W', 'W', 'W'},
        {'W', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'W', ' ', ' ', ' ', ' ', ' ', 'W'},
        {'W', ' ', 'W', 'W', 'W', 'W', ' ', 'W', 'W', 'W', 'W', 'W', 'W', ' ', 'W'},
        {'W', ' ', ' ', 'B', ' ', ' ', ' ', ' ', ' ', ' ', 'B', ' ', ' ', 'D', 'W'},
        {'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W'}
    };
    private final char[][] level5 = {
        {'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W'},
        {'W', 'D', ' ', ' ', '?', 'W', ' ', ' ', 'B', ' ', 'W', ' ', '?', ' ', 'W'},
        {'W', ' ', 'W', 'W', ' ', 'W', ' ', 'W', 'W', ' ', 'W', 'W', 'W', ' ', 'W'},
        {'W', ' ', ' ', ' ', ' ', ' ', ' ', 'W', ' ', ' ', ' ', ' ', 'W', ' ', 'W'},
        {'W', 'W', 'W', 'W', 'W', ' ', 'W', 'W', 'W', 'W', 'W', 'M', 'W', 'W', 'W'},
        {'W', ' ', ' ', ' ', 'W', ' ', 'W', ' ', ' ', ' ', 'W', ' ', ' ', ' ', 'W'},
        {'W', ' ', 'W', ' ', 'W', ' ', 'W', ' ', 'W', ' ', 'W', ' ', 'W', ' ', 'W'},
        {'W', ' ', 'W', ' ', ' ', ' ', ' ', ' ', 'W', ' ', ' ', ' ', 'W', ' ', 'W'},
        {'W', ' ', 'W', 'W', 'W', 'X', 'W', 'W', 'W', 'W', 'W', ' ', 'W', ' ', 'W'},
        {'W', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'W', ' ', 'W'},
        {'W', ' ', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', ' ', 'W'},
        {'W', ' ', 'W', ' ', '?', ' ', 'W', ' ', ' ', ' ', 'W', ' ', ' ', ' ', 'W'},
        {'W', ' ', 'W', ' ', 'W', ' ', 'B', ' ', 'W', ' ', 'B', ' ', 'W', ' ', 'W'},
        {'W', ' ', ' ', ' ', 'W', ' ', ' ', ' ', 'W', ' ', ' ', ' ', ' ', 'L', 'W'},
        {'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W', 'W'}
    };

    private final char[][][] allLevels = {level1, level2, level3, level4, level5};

    Image marioImg = new Image(getClass().getResourceAsStream("mario.png"));
    Image luigiImg = new Image(getClass().getResourceAsStream("Luigi.png"));
    Image wallImg = new Image(getClass().getResourceAsStream("wall.png"));
    Image destiImg = new Image(getClass().getResourceAsStream("Destination.png"));
    Image mistryImg = new Image(getClass().getResourceAsStream("mistry.png"));
    Image bossImg = new Image(getClass().getResourceAsStream("boss.png"));
    Image wall2Img = new Image(getClass().getResourceAsStream("wall2.png"));

    ImageView[][] cells = new ImageView[15][15];
    char[][] gameBoard = new char[15][15];
    int xposMario, yposMario;
    int xposLuigi, yposLuigi;
    int marioBonus = 0;
    int luigiBonus = 0;
    boolean marioAtDest = false;
    boolean luigiAtDest = false;
    boolean marioCanKillBoss = false;
    boolean luigiCanKillBoss = false;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        loadMap(allLevels[currentLevel]);
        gameGrid.setFocusTraversable(true);
        Platform.runLater(() -> gameGrid.requestFocus());
    }

    private void loadMap(char[][] map) {
        gameGrid.getChildren().clear();
    for (int row = 0; row < 15; row++) {
        for (int col = 0; col < 15; col++) {
            gameBoard[row][col] = ' ';
            if (cells[row][col] != null) {
                cells[row][col].setImage(null);
            }
        }
    }

    marioAtDest = false;
    luigiAtDest = false;
    marioCanKillBoss = false;
    luigiCanKillBoss = false;
    marioBonus = 0;
    luigiBonus = 0;

    for (int row = 0; row < map.length; row++) {
        for (int col = 0; col < map[row].length; col++) {
            ImageView tile = new ImageView();
            tile.setFitWidth(54);
            tile.setFitHeight(64);
            cells[row][col] = tile;
            char ch = map[row][col];
            switch (ch) {
                case 'W': tile.setImage(wallImg); break;
                case 'X': tile.setImage(wall2Img); break;
                case 'M':
                    xposMario = row;
                    yposMario = col;
                    tile.setImage(null);
                    break;
                case 'L':
                    xposLuigi = row;
                    yposLuigi = col;
                    tile.setImage(null);
                    break;
                case 'B': tile.setImage(bossImg); break;
                case '?': tile.setImage(mistryImg); break;
                case 'D': tile.setImage(destiImg); break;
                default: tile.setImage(null); break;
            }
            gameBoard[row][col] = ch;
            gameGrid.add(tile, col, row);
        }
    }

    if (xposMario >= 0 && yposMario >= 0) {
        cells[xposMario][yposMario].setImage(marioImg);
    }
    if (xposLuigi >= 0 && yposLuigi >= 0) {
        cells[xposLuigi][yposLuigi].setImage(luigiImg);
    }
    }

    @FXML
    public void handleKeyPress(KeyEvent event) {

        if (event.getCode() == KeyCode.W || event.getCode() == KeyCode.A || event.getCode() == KeyCode.S || event.getCode() == KeyCode.D) {
            moveCharacter(event.getCode(), 'C');
        } else if (event.getCode() == KeyCode.UP || event.getCode() == KeyCode.LEFT || event.getCode() == KeyCode.DOWN || event.getCode() == KeyCode.RIGHT) {
            moveCharacter(event.getCode(), 'L');
        }
    }

    private void moveCharacter(KeyCode code, char player) {
    int oldX = (player == 'C') ? xposMario : xposLuigi;
    int oldY = (player == 'C') ? yposMario : yposLuigi;
    int newX = oldX;
    int newY = oldY;
    switch (code) {
        case W: 
        case UP: newX--; 
            break;
        case A: 
        case LEFT: newY--; 
            break;
        case S: 
        case DOWN: newX++; 
            break;
        case D: 
        case RIGHT: newY++; 
            break;
        default: return;
    }
    if (newX < 0 || newY < 0 || newX >= 15 || newY >= 15) return;

    if (gameBoard[newX][newY] == '?') {
        if (player == 'C') marioBonus = 2;
        else luigiBonus = 2;
        gameBoard[newX][newY] = ' ';
    }

    if (gameBoard[newX][newY] == 'X') {
        if (player == 'C') marioCanKillBoss = true;
        else luigiCanKillBoss = true;
        gameBoard[newX][newY] = ' ';
    }

    if (gameBoard[newX][newY] == 'W') {
        if ((player == 'C' && marioBonus > 0) || (player == 'L' && luigiBonus > 0)) {
            if (player == 'C') marioBonus--;
            else luigiBonus--;
            int jumpX = newX;
            int jumpY = newY;
            switch (code) {
                case W: case UP: jumpX--; break;
                case A: case LEFT: jumpY--; break;
                case S: case DOWN: jumpX++; break;
                case D: case RIGHT: jumpY++; break;
            }
            if (jumpX < 0 || jumpY < 0 || jumpX >= 15 || jumpY >= 15) return;
            if (gameBoard[jumpX][jumpY] == 'W') return;
            newX = jumpX;
            newY = jumpY;
        } else {
            return;
        }
    }

    if (gameBoard[newX][newY] == 'B') {
        if ((player == 'C' && marioCanKillBoss) || (player == 'L' && luigiCanKillBoss)) {
            gameBoard[newX][newY] = ' ';
            if (player == 'C') marioCanKillBoss = false;
            else luigiCanKillBoss = false;
        } else {
            try {
                gameOver();
            } catch (IOException ex) {}
            return;
        }
    }

    boolean chOnDest = (gameBoard[oldX][oldY] == 'D');

    if ((player == 'C' && !(oldX == xposLuigi && oldY == yposLuigi)) || 
        (player == 'L' && !(oldX == xposMario && oldY == yposMario))) {
        gameBoard[oldX][oldY] = chOnDest ? 'D' : ' ';
    }

    if (player == 'C') {
        xposMario = newX;
        yposMario = newY;
    } else {
        xposLuigi = newX;
        yposLuigi = newY;
    }

    positionUpdate(oldX, oldY);
    positionUpdate(newX, newY);

    marioAtDest = (xposMario >= 0 && yposMario >= 0 && gameBoard[xposMario][yposMario] == 'D');
    luigiAtDest = (xposLuigi >= 0 && yposLuigi >= 0 && gameBoard[xposLuigi][yposLuigi] == 'D');
    marioAndLuigiAtDest();
}

    public void positionUpdate(int row, int col) {
        ImageView imgView = cells[row][col];
        if (imgView == null) return;

        if (row == xposMario && col == yposMario) {
            imgView.setImage(marioImg);
        } else if (row == xposLuigi && col == yposLuigi) {
            imgView.setImage(luigiImg);
        } else {
            switch (gameBoard[row][col]) {
                case 'W': imgView.setImage(wallImg); break;
                case 'X': imgView.setImage(wall2Img); break;
                case 'D': imgView.setImage(destiImg); break;
                case '?': imgView.setImage(mistryImg); break;
                case 'B': imgView.setImage(bossImg); break;
                default: imgView.setImage(null); break;
            }
        }
    }

    private void goToNextLevel() throws IOException {
        if (xposMario >= 0 && yposMario >= 0) {
        if (cells[xposMario][yposMario] != null) {
            cells[xposMario][yposMario].setImage(null);
        }
    }
    if (xposLuigi >= 0 && yposLuigi >= 0) {
        if (cells[xposLuigi][yposLuigi] != null) {
            cells[xposLuigi][yposLuigi].setImage(null);
        }
    }
        
        currentLevel++;
        if (currentLevel < allLevels.length) {
            loadMap(allLevels[currentLevel]);
        } else {
            SecondaryController.setGameResult(true);
            App.setRoot("secondary");
        }
        
    }

    private void gameOver() throws IOException {
        SecondaryController.setGameResult(false);
        App.setRoot("secondary");
    }

    private void marioAndLuigiAtDest() {
        if (marioAtDest && luigiAtDest) {
            try {
                xposMario = -1;
                yposMario = -1;
                xposLuigi = -1;
                yposLuigi = -1;
                goToNextLevel();
            } catch (IOException ex) {}
        }
    }
}