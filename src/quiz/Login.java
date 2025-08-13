package quiz;

import javax.lang.model.type.NullType;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login extends JFrame implements ActionListener {
    JButton rules, back;
    JTextField text;


    //    constructor
    Login() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);//no need of your layout we will use our own layout

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/login.jpeg"));
        JLabel image = new JLabel(i1);
        image.setBounds(0, 0, 600, 500);
        add(image);

        JLabel heading = new JLabel("Simple minds");
        heading.setBounds(750, 20, 300, 60);
        heading.setFont(new Font("Viner Hand ITC", Font.BOLD, 40));
        heading.setForeground(new Color(67, 56, 156));
        add(heading);


        JLabel name = new JLabel("Enter  your  name");
        name.setBounds(790, 100, 240, 50);
        name.setFont(new Font("COmic sans ms", Font.BOLD, 20));
        name.setForeground(new Color(67, 56, 156));
        add(name);

        text = new JTextField();
        text.setBounds(750, 150, 250, 25);
        text.setFont(new Font("arial black", Font.PLAIN, 20));
        text.setForeground(new Color(0, 0, 0));
        add(text);

        rules = new JButton("rules");
        rules.setBounds(750, 185, 100, 33);
        rules.setBackground(new Color(0, 120, 215));
        rules.setForeground(Color.WHITE);
        rules.addActionListener(this);
        add(rules);

        back = new JButton("back");
        back.setBounds(900, 185, 100, 33);
        back.setBackground(new Color(0, 120, 215));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);


        setSize(1200, 500);
        setLocation(100, 125);
        setVisible(true);

    }

    public static void main(String[] args) {
        new Login();

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == rules) {
            String name = text.getText();
            setVisible(false);
            new Rules(name);

        } else if (e.getSource() == back) {
            setVisible(false);
        }

    }
}
