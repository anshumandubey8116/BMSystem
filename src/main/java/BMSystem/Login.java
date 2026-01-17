package BMSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Login extends JFrame implements ActionListener {
    JButton clear, loginButton,signup;
    JTextField cardTextField;
    JPasswordField pinTextField;
    Login(){


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        Image i2=i1.getImage().getScaledInstance(100,100,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel label = new JLabel(i3);
        label.setBounds(70,10,100,100);
        add(label);

        JLabel text=new JLabel("Welcome to the ATM");
        text.setFont(new Font("Times New Roman",Font.BOLD,38));
        text.setBounds(200,40,400,40);
        add(text);

        JLabel CardNO=new JLabel("CARD NO : ");
        CardNO.setFont(new Font("Times New Roman",Font.BOLD,38));
        CardNO.setBounds(70,150,400,40);
        add(CardNO);
        cardTextField=new JTextField();
        cardTextField.setBounds(300,150,400,40);
        add(cardTextField);

        JLabel pin=new JLabel("PIN : ");
        pin.setFont(new Font("Times New Roman",Font.BOLD,38));
        pin.setBounds(70,230,400,40);
        add(pin);
        pinTextField=new JPasswordField();
        pinTextField.setBounds(300,230,400,40);
        add(pinTextField);

        loginButton=new JButton("SIGN IN");
        loginButton.setBounds(300,300,150,40);
        loginButton.setBackground(Color.BLACK);
        loginButton.setForeground(Color.WHITE);
        loginButton.addActionListener(this);
        add(loginButton);


        clear=new JButton("CLEAR");
        clear.setBounds(550,300,150,40);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        add(clear);

        signup=new JButton("SIGN UP");
        signup.setBounds(300,370,400,40);
        signup.setBackground(Color.BLACK);
        signup.setForeground(Color.WHITE);
        signup.addActionListener(this);
        add(signup);

        setLayout(null);
        getContentPane().setBackground(Color.white);
        setTitle("Automated Teller Machine");
        setSize(800,600);
        setLocation(50,200);
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==loginButton){
            dispose();
            Conn conn=new Conn();
            String cardno=cardTextField.getText();
            String pin=pinTextField.getText();
            String query="select * from login";
            new Login();
        } else if (ae.getSource()==clear) {
            cardTextField.setText("");
            pinTextField.setText("");
        }
        else if (ae.getSource()==signup){
            setVisible(false);
            new SignUpOne().setVisible(true);

        }
    }
    public static void main(String[] args) {
        new Login().setVisible(true);
    }
}
