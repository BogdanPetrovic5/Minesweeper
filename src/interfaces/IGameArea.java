package interfaces;

import model.Field;

import javax.swing.*;

public interface IGameArea {
    void openField();
    Field[][] getFieldButtons();
    void gameOver(String message);
}
