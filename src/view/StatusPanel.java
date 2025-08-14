package view;

import controller.GameController;
import interfaces.IStatusPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StatusPanel extends JPanel implements IStatusPanel {
    public JLabel status;
    Timer timer;
    public int seconds = 0;
    public int minutes = 0;
    public StatusPanel(GameController controller, int width, int height){
        controller.setStatusPanelInterface(this);
        this.setPreferredSize(new Dimension(width, height));
        status = new JLabel("Time: " + seconds +"s");
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                seconds += 1;
                if(seconds >= 60){
                    seconds = 0;
                    minutes += 1;
                }
                if(minutes == 0) status.setText("Time: " + seconds + "s");
                else status.setText("Time: " + minutes + "m" + " " + seconds + "s");
            }
        });
        status.setFont(new Font("Arial", Font.BOLD, 24));
        add(status);

    }

    @Override
    public void startTimer() {

        timer.start();

    }

    @Override
    public void resetTimer() {
        timer.stop();
        seconds = 0;
        minutes = 0;
        status.setText("Time: " + seconds + "s");
    }


}
