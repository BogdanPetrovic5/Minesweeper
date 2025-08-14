package controller;

import interfaces.IGameArea;
import interfaces.IStatusPanel;
import model.Field;

import javax.swing.*;
import java.util.*;

public class GameController {
    private IStatusPanel _statusPanel;
    private IGameArea _gameArea;
    private Field[][] fields;
    private static int calls = 0;
    private Queue<Field> _queue;
    private List<Field> _visited;
    private int directionsX[] = {-1,-1, -1, 0, 0, 1 , 1 , 1};
    private int directionsY[] = {1,-1, 0, -1, 1, -1 , 1 ,0};
    private int _openedField = 0;
    private int _difference = 0;
    private int _guessedFlags = 0;
    private String[] urls = {
            "/assets/0.png",
            "/assets/1.png",
            "/assets/2.png",
            "/assets/3.png",
            "/assets/4.png",
            "/assets/5.png",
            "/assets/6.png",
            "/assets/7.png",
            "/assets/8.png"
    };
    public GameController(int _rows, int _cols){
        _difference = _rows * _cols - 10;
    }
    public void setStatusPanelInterface(IStatusPanel statusPanel){
        this._statusPanel = statusPanel;
    }
    public void setGameAreaInterface(IGameArea gameArea){
        this._gameArea = gameArea;
    }

    public void restartGame(){
        fields = _gameArea.getFieldButtons();
        calls = 0;
        _openedField = 0;
        for(int i = 0; i < fields.length;i++){
            for(int j = 0; j < fields[i].length;j++){
                fields[i][j].isMine = false;
                fields[i][j].isFlag = false;
                fields[i][j].isOpen = false;
                fields[i][j].setIcon("/assets/10.png");


            }
        }
        _statusPanel.resetTimer();
    }
    private void _initializeMines(Field field){

        _visited = new ArrayList<>();
        int minesNumber = 0;
        Random random = new Random();



        while(minesNumber != 10){

            int randomX;
            int randomY;
            do{
               randomX = random.nextInt(fields.length);
               randomY = random.nextInt(fields.length);

            }while((randomX == field.i && randomY == field.j) || fields[randomX][randomY].isMine || isNoMineZone(field, randomX, randomY));

            fields[randomX][randomY].isMine = true;
//            fields[randomX][randomY].setIcon("/assets/9.png");
            minesNumber += 1;
        }
    }
    public void setFlag(Field field){
        if(field.isFlag){
            field.setIcon("/assets/12.png");
            field.isFlag = false;
        }else {
            field.setIcon("/assets/11.png");
            field.isFlag = true;
            if(field.isMine) _guessedFlags += 1;
        }
        if(_guessedFlags == 10)  _gameArea.gameOver("You won! Would you like to start again?");
    }

    private boolean isNoMineZone(Field field, int randomX, int randomY){


        for(int i = 0; i < directionsX.length;i++){
            int currDirectionX = field.i + directionsX[i];
            int currDirectionY = field.j + directionsY[i];
            if(currDirectionX >= 0 && currDirectionY < fields.length && currDirectionX < fields[0].length && currDirectionY >= 0){
                if(currDirectionX == randomX && currDirectionY == randomY){
                    return true;
                }

            }
        }
        return false;
    }
    public boolean checkFields(Field field){
        calls += 1;
        fields = _gameArea.getFieldButtons();
        _queue = new LinkedList<>();
        if(calls == 1){

            _initializeMines(field);
            _statusPanel.startTimer();
        }
        _openField(field);
        return  false;
    }

    private void _openField(Field field){

        field.isOpen = true;
        _visited.add(field);
        if(field.isMine){
            _showMines();
            _gameArea.gameOver("You lost! Would you like to start new game?");
            return;
        }
        field.setIcon("/assets/0.png");

        _startSearch(field);
        System.out.println(_openedField);
        if(_difference == _openedField) _gameArea.gameOver("You won! Would you like to start again?");

    }
    private void _showMines(){
        for(int i = 0; i< fields.length;i++){
            for(int j = 0; j < fields[i].length;j++){
                if(fields[i][j].isMine) fields[i][j].setIcon("/assets/9.png");
            }
        }
    }
    private void _startSearch(Field start){
       _queue.add(start);
       while (!_queue.isEmpty()){
           Field current = _queue.poll();
           int mineCount = this._countMines(current);

           if(mineCount == 0){
               for(int i = 0; i < 8; i++){
                   int currDirectionX = current.i + directionsX[i];
                   int currDirectionY = current.j + directionsY[i];

                   if(currDirectionX >= 0 && currDirectionY < fields.length && currDirectionX < fields[0].length && currDirectionY >= 0){
                       if(!fields[currDirectionX][currDirectionY].isMine && !fields[currDirectionX][currDirectionY].isOpen){
                           fields[currDirectionX][currDirectionY].isOpen = true;

                           fields[currDirectionX][currDirectionY].setIcon("/assets/0.png");
                           _queue.add(fields[currDirectionX][currDirectionY]);


                       }
                   }
               }
           }else{
               current.isOpen = true;

               _setIcon(current, mineCount);
           }
           _openedField += 1;

       }
    }
    private void _setIcon(Field current, int mineCount){
        current.setIcon(urls[mineCount]);
    }

    private int _countMines(Field current){
        int mines = 0;
        for(int i = 0; i < directionsX.length;i++){
            int currDirectionX = current.i + directionsX[i];
            int currDirectionY = current.j + directionsY[i];
            if(currDirectionX >= 0 && currDirectionY < fields.length && currDirectionX < fields[0].length && currDirectionY >= 0){
                if(fields[currDirectionX][currDirectionY].isMine){

                    mines += 1;
                }
            }

        }
        return mines;
    }
}
