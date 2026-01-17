package BMSystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.Random;

public class SignupThree extends JFrame implements ActionListener {
    JRadioButton r1, r2, r3, r4;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    JButton submit, cancel;
    String formno;

    SignupThree(String formno){
        this.formno = formno;
        setLayout(null);

        JLabel l1 = new JLabel("Page 3 : Account Details ");
        l1.setFont(new Font("Raleway", Font.BOLD, 30));
        l1.setBounds(280, 40, 400, 40);
        add(l1);

        JLabel type = new JLabel("Account Type");
        type.setFont(new Font("Raleway", Font.BOLD, 22));
        type.setBounds(100, 120, 200, 30);
        add(type);

        r1 = new JRadioButton("Saving Account");
        r1.setFont(new Font("Raleway", Font.BOLD, 20));
        r1.setBounds(300, 120, 200, 30);
        add(r1);

        r2 = new JRadioButton("Fixed Deposit Account");
        r2.setFont(new Font("Raleway", Font.BOLD, 20));
        r2.setBounds(500, 120, 280, 30);
        add(r2);

        r3 = new JRadioButton("Current Account");
        r3.setFont(new Font("Raleway", Font.BOLD, 20));
        r3.setBounds(300, 160, 200, 30);
        add(r3);

        r4 = new JRadioButton("Recurring Deposit Account");
        r4.setFont(new Font("Raleway", Font.BOLD, 20));
        r4.setBounds(500, 160, 330, 30);
        add(r4);

        ButtonGroup accountGroup = new ButtonGroup();
        accountGroup.add(r1);
        accountGroup.add(r2);
        accountGroup.add(r3);
        accountGroup.add(r4);

        JLabel card = new JLabel("Card Number : ");
        card.setFont(new Font("Raleway", Font.BOLD, 22));
        card.setBounds(100, 260, 200, 30);
        add(card);

        JLabel number = new JLabel("XXXX-XXXX-XXXX-1234");
        number.setFont(new Font("Raleway", Font.BOLD, 22));
        number.setBounds(300, 260, 280, 30);
        add(number);

        JLabel desc = new JLabel("Your 16 Digit Card Number");
        desc.setFont(new Font("Raleway", Font.BOLD, 12));
        desc.setBounds(100, 295, 280, 15);
        add(desc);

        JLabel ppin = new JLabel("PIN : ");
        ppin.setFont(new Font("Raleway", Font.BOLD, 22));
        ppin.setBounds(100, 350, 280, 30);
        add(ppin);

        JLabel pinexample = new JLabel("XXXX");
        pinexample.setFont(new Font("Raleway", Font.BOLD, 22));
        pinexample.setBounds(300, 350, 280, 30);
        add(pinexample);

        JLabel pindesc = new JLabel("Your 4 digit password");
        pindesc.setFont(new Font("Raleway", Font.BOLD, 12));
        pindesc.setBounds(100, 385, 280, 15);
        add(pindesc);

        JLabel services = new JLabel("Services required");
        services.setFont(new Font("Raleway", Font.BOLD, 22));
        services.setBounds(100, 450, 280, 30);
        add(services);

        c1 = new JCheckBox("ATM CARD");
        c1.setFont(new Font("Raleway", Font.BOLD, 16));
        c1.setBounds(100, 500, 200, 30);
        add(c1);

        c2 = new JCheckBox("INTERNET BANKING");
        c2.setFont(new Font("Raleway", Font.BOLD, 16));
        c2.setBounds(350, 500, 200, 30);
        add(c2);

        c3 = new JCheckBox("MOBILE BANKING");
        c3.setFont(new Font("Raleway", Font.BOLD, 16));
        c3.setBounds(100, 550, 200, 30);
        add(c3);

        c4 = new JCheckBox("EMAIL & SMS ALERTS");
        c4.setFont(new Font("Raleway", Font.BOLD, 16));
        c4.setBounds(350, 550, 200, 30);
        add(c4);

        c5 = new JCheckBox("CHEQUE BOOK");
        c5.setFont(new Font("Raleway", Font.BOLD, 16));
        c5.setBounds(100, 600, 200, 30);
        add(c5);

        c6 = new JCheckBox("E-STATEMENT");
        c6.setFont(new Font("Raleway", Font.BOLD, 16));
        c6.setBounds(350, 600, 200, 30);
        add(c6);

        c7 = new JCheckBox("I hereby declare that the above entered details are correct to the best of my knowledge ");
        c7.setFont(new Font("Raleway", Font.BOLD, 16));
        c7.setBounds(100, 680, 600, 30);
        add(c7);

        submit = new JButton("Submit");
        submit.setFont(new Font("Raleway", Font.BOLD, 16));
        submit.setBackground(Color.black);
        submit.setForeground(Color.white);
        submit.addActionListener(this);
        submit.setBounds(350, 730, 200, 30);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBackground(Color.black);
        cancel.setForeground(Color.white);
        cancel.setFont(new Font("Raleway", Font.BOLD, 16));
        cancel.setBounds(100, 730, 200, 30);
        cancel.addActionListener(this);
        add(cancel);

        getContentPane().setBackground(Color.white);

        setSize(850, 820);
        setLocation(350, 0);
        setVisible(true);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == submit){
            String accountType = null;
            if(r1.isSelected()){
                accountType = "Saving Account";
            } else if(r2.isSelected()){
                accountType = "Fixed Deposit Account";
            } else if(r3.isSelected()){
                accountType = "Current Account";
            } else if(r4.isSelected()){
                accountType = "Recurring Deposit Account";
            }

            Random random = new Random();
            String cardnumber = "" + Math.abs((random.nextLong() % 90000000L) + 5040936000000000L);
            String pinnumber = "" + Math.abs((random.nextLong() % 9000L) + 1000L);

            String facility = "";
            if (c1.isSelected()){
                facility = facility + " ATM CARD";
            }
            if(c2.isSelected()){
                facility = facility + " INTERNET BANKING";
            }
            if(c3.isSelected()){
                facility = facility + " MOBILE BANKING";
            }
            if(c4.isSelected()){
                facility = facility + " EMAIL & SMS ALERTS";
            }
            if(c5.isSelected()){
                facility = facility + " CHEQUE BOOK";
            }
            if(c6.isSelected()){
                facility = facility + " E-STATEMENT";
            }

            try{
                if(accountType == null){
                    JOptionPane.showMessageDialog(null, "Please select an account type");
                } else if(!c7.isSelected()){
                    JOptionPane.showMessageDialog(null, "Please accept the declaration");
                } else {
                    Conn conn = new Conn();
                    String query = "insert into signupthree values('" + formno + "','" + accountType + "','" + cardnumber + "','" + pinnumber + "','" + facility + "')";
                    conn.s.executeUpdate(query);

                    JOptionPane.showMessageDialog(null, "Card Number: " + cardnumber + "\nPin: " + pinnumber);

                    setVisible(false);
                    // Navigate to next pagee (Login or Deposit)
                    // new Login().setVisible(true);
                }
            } catch (Exception e){
                System.out.println(e);
                e.printStackTrace();
            }
        } else if (ae.getSource() == cancel){
            setVisible(false);
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new SignupThree("");
    }
}
