//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package quiz;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Score extends JFrame implements ActionListener {
    Score(String name, int score) {
        this.setBounds(400, 150, 750, 550);
        this.getContentPane().setBackground(Color.WHITE);
        this.setLayout((LayoutManager)null);
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/score.png"));
        Image i2 = i1.getImage().getScaledInstance(300, 250, 1);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 200, 300, 250);
        this.add(image);
        JLabel heading = new JLabel("Thank you " + name + " for  playing  Simple Minds!");
        heading.setBounds(40, 30, 700, 50);
        heading.setFont(new Font("VIner hand itc", 0, 30));
        heading.setForeground(new Color(0,128,0));
        this.add(heading);
        JLabel lblscore = new JLabel("Your score : " + score);
        lblscore.setBounds(420, 190, 300, 30);
        lblscore.setFont(new Font("Finer", 0, 35));
        lblscore.setForeground(Color.BLUE);
        this.add(lblscore);
        JButton submit = new JButton("Play Again");
        submit.setBounds(460, 250, 120, 35);
        submit.setBackground(new Color(138, 43, 226));
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        this.add(submit);
        this.setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        this.setVisible(false);
        new Login();
    }

    public static void main(String[] args) {
        new Score("user", 0);
    }
}
