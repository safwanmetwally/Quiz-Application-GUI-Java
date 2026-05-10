package quiz.application;

import javax.swing.*;// JFrame and JButton
import java.awt.*;// color and font
import java.awt.event.*;// action

public class Login extends JFrame implements ActionListener{// we implement from ActionListener due to any event we need to do
 
    JButton start, close;
    JTextField tfname;
    
    Login() { 
        //getContentPane().setBackground(Color.WHITE);//to make the background white
        setLayout(null);// means i will handle arrange and organiztion of layout by my self
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo4.jpeg"));// this from ai we need to add image because we are funny
        JLabel image = new JLabel(i1); //الجافا مش بتعرض صور بشكل مباشر لازم تتحط جوا برواز
        image.setBounds(0, 0, 600, 500); //control the place and shape of the photo 
        add(image);
        
        JLabel heading = new JLabel("Quizzzz");
        heading.setBounds(795, 70, 300, 45);
        heading.setFont(new Font("Viner Hand ITC", Font.BOLD, 40)); // name of the font and so on
        heading.setForeground(new Color(30, 144, 254));
        add(heading);
        
        JLabel name = new JLabel("Enter your name");
        name.setBounds(810, 150, 300, 20);
        name.setFont(new Font("Mongolian Baiti", Font.BOLD, 18));// name of the font and so on
        name.setForeground(new Color(30, 144, 254));
        add(name);
        
        tfname = new JTextField();// tfname will keep my name inside it by saving it in tfname.gettext();
        tfname.setBounds(735, 200, 300, 25);
        tfname.setFont(new Font("Times New Roman", Font.BOLD, 20));
        add(tfname);
        
        start = new JButton("start");// properties of the font and so on
        start.setBounds(915, 270, 120, 25);
        start.setBackground(new Color(30, 144, 254));
        start.setForeground(Color.WHITE);
        start.addActionListener(this);// class ActionListener to the button if someone clicked u come tell me and i will handle the  
        add(start);
        
        close = new JButton("close");// properties of the font and so on
        close.setBounds(735, 270, 120, 25);
        close.setBackground(new Color(30, 144, 254));
        close.setForeground(Color.WHITE);
        close.addActionListener(this);
        add(close);
        
        setSize(1200, 500);
        setLocation(200, 150);
        setVisible(true);
    }
    
    // the next function is built in function responsible about event handling 
    public void actionPerformed(ActionEvent ae) {// this means which button has been clicked
        if (ae.getSource() == start) { // ae.getsource this refer to the button that has been clicked
            String name = tfname.getText(); // get the name from tfname -> like safwan
            setVisible(false); // remove login page 
            new Quiz(name);// sent name to next page    the word new related to the memory things i told code to take part in the memory
        } else if (ae.getSource() == close) {
            setVisible(false);// remove login page and close the program
        }
    }
    
    public static void main(String[] args) {
        new Login();
    }
}