package view;

import controller.GameController;
import interfaces.IGameArea;
import model.Field;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GameArea extends JPanel implements IGameArea {
    private Field[][] _fieldsButtons;
    private GameController _controller;
    public GameArea(GameController controller, int rows, int cols, int cellSize){
        this.setPreferredSize(new Dimension(cols * cellSize, rows * cellSize));

        this.setLayout(new GridLayout(rows,cols));
        this._controller = controller;
        _controller.setGameAreaInterface(this);
        this._fieldsButtons = new Field[rows][cols];
        this._initializeField();

        this.setVisible(true);
    }

    private void _initializeField(){
        for(int i = 0; i < _fieldsButtons.length;i++){
            for(int j = 0; j < _fieldsButtons.length; j++){
                Field field = new Field();
                final int x = i;
                final int y = j;
                field.setIcon("/assets/10.png");

                field.setFocusable(false);
                field.i = x;
                field.j = y;
                field.isOpen = false;
                field.addActionListener(e->{
                    _controller.checkFields(field);
                });
                field.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        if(e.getButton() == MouseEvent.BUTTON3){
                            _controller.setFlag(field);
                        }
                    }
                });

                _fieldsButtons[i][j] = field;
                this.add(field);
            }
        }
    }

    @Override
    public void openField() {

    }
    public Field[][] getFieldButtons(){
        return _fieldsButtons;
    }

    @Override
    public void gameOver(String message) {
        int option = JOptionPane.showOptionDialog(this, message, "Game Over!", JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE, null, new String[]{"Yes", "No"}, "Yes");
        if(option == 0){
            _controller.restartGame();
        }else System.exit(0);
    }
}
