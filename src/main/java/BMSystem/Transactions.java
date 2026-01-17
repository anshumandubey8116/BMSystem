package BMSystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Transactions extends JFrame implements ActionListener {

    JLabel deposit, cashWithdraw, fastCash, miniStatement, pinChange, balanceEnquiry, exit;
    String formno;

    Transactions(String formno) {
        this.formno = formno;
        setLayout(null);

        // Load ATM background image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        // Heading
        JLabel text = new JLabel("Please select your Transaction");
        text.setBounds(210, 300, 700, 35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);

        // Left side options
        deposit = new JLabel("Deposit");
        deposit.setBounds(170, 415, 150, 30);
        deposit.setForeground(Color.BLACK);
        deposit.setFont(new Font("System", Font.BOLD, 14));
        deposit.setOpaque(true);
        deposit.setBackground(Color.WHITE);
        deposit.setHorizontalAlignment(SwingConstants.CENTER);
        deposit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        deposit.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                setVisible(false);
                // new Deposit(formno).setVisible(true);
                System.out.println("Deposit clicked");
            }
        });
        image.add(deposit);

        fastCash = new JLabel("Fast Cash");
        fastCash.setBounds(170, 450, 150, 30);
        fastCash.setForeground(Color.BLACK);
        fastCash.setFont(new Font("System", Font.BOLD, 14));
        fastCash.setOpaque(true);
        fastCash.setBackground(Color.WHITE);
        fastCash.setHorizontalAlignment(SwingConstants.CENTER);
        fastCash.setCursor(new Cursor(Cursor.HAND_CURSOR));
        fastCash.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                setVisible(false);
                // new FastCash(formno).setVisible(true);
                System.out.println("Fast Cash clicked");
            }
        });
        image.add(fastCash);

        pinChange = new JLabel("Pin Change");
        pinChange.setBounds(170, 485, 150, 30);
        pinChange.setForeground(Color.BLACK);
        pinChange.setFont(new Font("System", Font.BOLD, 14));
        pinChange.setOpaque(true);
        pinChange.setBackground(Color.WHITE);
        pinChange.setHorizontalAlignment(SwingConstants.CENTER);
        pinChange.setCursor(new Cursor(Cursor.HAND_CURSOR));
        pinChange.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                setVisible(false);
                // new PinChange(formno).setVisible(true);
                System.out.println("Pin Change clicked");
            }
        });
        image.add(pinChange);

        // Right side options
        cashWithdraw = new JLabel("Cash Withdraw");
        cashWithdraw.setBounds(355, 415, 150, 30);
        cashWithdraw.setForeground(Color.BLACK);
        cashWithdraw.setFont(new Font("System", Font.BOLD, 14));
        cashWithdraw.setOpaque(true);
        cashWithdraw.setBackground(Color.WHITE);
        cashWithdraw.setHorizontalAlignment(SwingConstants.CENTER);
        cashWithdraw.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cashWithdraw.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                setVisible(false);
                // new Withdrawl(formno).setVisible(true);
                System.out.println("Cash Withdraw clicked");
            }
        });
        image.add(cashWithdraw);

        miniStatement = new JLabel("Mini Statement");
        miniStatement.setBounds(355, 450, 150, 30);
        miniStatement.setForeground(Color.BLACK);
        miniStatement.setFont(new Font("System", Font.BOLD, 14));
        miniStatement.setOpaque(true);
        miniStatement.setBackground(Color.WHITE);
        miniStatement.setHorizontalAlignment(SwingConstants.CENTER);
        miniStatement.setCursor(new Cursor(Cursor.HAND_CURSOR));
        miniStatement.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                // new MiniStatement(formno).setVisible(true);
                System.out.println("Mini Statement clicked");
            }
        });
        image.add(miniStatement);

        balanceEnquiry = new JLabel("Balance Enquiry");
        balanceEnquiry.setBounds(355, 485, 150, 30);
        balanceEnquiry.setForeground(Color.BLACK);
        balanceEnquiry.setFont(new Font("System", Font.BOLD, 14));
        balanceEnquiry.setOpaque(true);
        balanceEnquiry.setBackground(Color.WHITE);
        balanceEnquiry.setHorizontalAlignment(SwingConstants.CENTER);
        balanceEnquiry.setCursor(new Cursor(Cursor.HAND_CURSOR));
        balanceEnquiry.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                setVisible(false);
                // new BalanceEnquiry(formno).setVisible(true);
                System.out.println("Balance Enquiry clicked");
            }
        });
        image.add(balanceEnquiry);

        // Exit button
        exit = new JLabel("Exit");
        exit.setBounds(355, 520, 150, 30);
        exit.setForeground(Color.BLACK);
        exit.setFont(new Font("System", Font.BOLD, 14));
        exit.setOpaque(true);
        exit.setBackground(Color.WHITE);
        exit.setHorizontalAlignment(SwingConstants.CENTER);
        exit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        exit.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                System.exit(0);
            }
        });
        image.add(exit);

        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {


    }

    public static void main(String[] args) {
        new Transactions("");
    }
}
