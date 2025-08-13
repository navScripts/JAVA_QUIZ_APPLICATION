package quiz;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.EventListener;

public class Rules extends JFrame  implements ActionListener {
String name;
JButton back,start;
     Rules(String name){

         this.name=name;
         getContentPane().setBackground(Color.WHITE);
         setLayout(null);



         JLabel heading=new JLabel("Welcome "+name.toUpperCase()+" to the ultimate quiz experience!!");
         heading.setBounds(50,10,900,60);
         heading.setFont(new Font("Fenix", Font.BOLD,35));
         heading.setForeground(new Color(0,128,0));
         add(heading);

         JLabel rules=new JLabel();
         rules.setBounds(50,10,900,450);
         rules.setFont(new Font("Tahoma", Font.PLAIN,16));
         rules.setForeground(new Color(138, 43, 226));
         rules.setText(
                 "<html>"+
                         "1. All participants must adhere to the instructions provided and answer each question accurately." + "<br><br>" +
                         "2. Participants are expected to maintain a respectful and focused demeanor throughout the duration of the quiz" + "<br><br>" +
                         "3. Use of any unauthorized materials or resources during the quiz is strictly prohibited." + "<br><br>" +
                         "4. participants should have access to a stable internet connection and compatible device ." + "<br><br>" +
                         "5. Any attempt to cheat or engage in dishonest behavior will result in immediate disqualification from the quiz" + "<br><br>" +
                         "6. Questions should be answered concisely and clearly, avoiding unnecessary elaboration or storytelling" + "<br><br>" +
                         "7. Brace yourself, this paper is not for the faint hearted" + "<br><br>" +
                         "8. May you know more than what John Snow knows, Good Luck" + "<br><br>" +
                         "<html>"
         );

         back =new JButton("back");
         back.setBounds(300,400,100,33);
         back.setBackground(new Color(0, 100, 71));
         back.setForeground(Color.WHITE);
         back.addActionListener(this);
         add(back);

         start =new JButton("start");
         start.setBounds(450,400,100,33);
         start.setBackground(new Color(0, 100, 71));
         start.setForeground(Color.WHITE);
         start.addActionListener(this);
         add(start);


         add(rules);

         setSize(900,500);
         setLocation(200,125);
         setVisible(true);


    }

    public static void main(String[] args) {
        new Rules("User");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
         if(e.getSource()==start){
             this.setVisible(false);
             new Quiz(this.name);
             
         } else if (e.getSource()==back) {
             setVisible(false);
             new Login();
             
         }

    }
}
