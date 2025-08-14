package view;

import controller.GameController;

import javax.swing.*;
import java.awt.*;

public class GameInterface extends JFrame {
    private int _rows = 9;
    private int _cols = 9;
    private int _cellSize = 50;
    private GameArea minefield;
    private ControlPanel controlPanel;
    private StatusPanel statusPanel;
    private GameController controller;
    public GameInterface(){
        this.setTitle("Minesweeper");
        this.setSize(_cols*_cellSize, _rows*_cellSize + 100);
        this.setIconImage(null);
        this.setLayout(new BorderLayout());
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        controller = new GameController(_rows, _cols);
        minefield = new GameArea(controller, _rows, _cols, _cellSize);
        controlPanel = new ControlPanel(_cols*_cellSize, 50);
        statusPanel = new StatusPanel(controller,_cols*_cellSize, 50);

        this.add(minefield, BorderLayout.CENTER);
        this.add(controlPanel, BorderLayout.NORTH);
        this.add(statusPanel, BorderLayout.SOUTH);
        this.setVisible(true);

    }

}
