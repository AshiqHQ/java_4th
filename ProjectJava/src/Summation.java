import javax.swing.*;

import java.awt.Color;
import java.awt.event.*;

public class Summation {
    public static void main(String[] args){

        JFrame jf = new JFrame("Sum Calculator");
        jf.setSize(500, 500);
        jf.setLayout(null);
        
        JLabel l1 = new JLabel("firstNum");
        l1.setBounds(30, 80, 50, 30);
        jf.add(l1);
        JLabel l2 = new JLabel("secondNum");
        l2.setBounds(30, 160, 70, 30);
        jf.add(l2);
        JLabel l3 = new JLabel("Result:");
        l3.setBounds(370, 120, 50, 30);
        jf.add(l3);
        JLabel l4 = new JLabel("___");
        l4.setBounds(420, 120, 50, 30);
        jf.add(l4);

        JTextField txt1 = new JTextField();
        txt1.setBounds(130, 80, 200, 30);
        jf.add(txt1);
        JTextField txt2 = new JTextField();
        txt2.setBounds(130, 160, 200, 30);
        jf.add(txt2);

        JButton b = new JButton();
        b.setText("Sum");
        b.setBounds(200, 300, 70, 30);
        ActionListener a = new ActionListener() {
            public void actionPerformed(ActionEvent e){
                
                try{
                    int num1 = Integer.parseInt(txt1.getText());
                    int num2 = Integer.parseInt(txt2.getText());
                    int sum = num1 + num2;
                    l4.setText(""+sum);
                }
                catch (NumberFormatException ex){
                    l4.setText("Invalid Input");
                }
            }
        };
        b.addActionListener(a);
        jf.add(b);
        jf.setVisible(true);
        jf.setBackground(new Color(0,0,0));
        jf.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

    }
}

