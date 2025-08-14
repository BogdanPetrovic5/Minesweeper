package model;

import javax.swing.*;
import java.awt.*;

public class Field extends JButton {
    public boolean isMine = false;
    public boolean isOpen = false;
    public boolean isFlag = false;
    public int i;
    public int j;
    public Field(){

    }

    public void setIcon(String url){
        ImageIcon icon = new ImageIcon(getClass().getResource(url));
        Image originalImage = icon.getImage();
        Image resizedImage = originalImage.getScaledInstance(50,50, Image.SCALE_SMOOTH);
        icon = new ImageIcon(resizedImage);

        this.setIcon(icon);
    }


}
