package BMSystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignUpTwo extends JFrame implements ActionListener{

    JComboBox religionBox, categoryBox, incomeBox, educationBox, occupationBox;
    JTextField panTextField, aadharTextField;
    JButton next;
    JRadioButton syes, sno, eyes, eno;
    String formno;

    SignUpTwo(String formno) {
        this.formno = formno;

        JLabel additionalDetails = new JLabel("Page 2 : Additional Details ");
        additionalDetails.setFont(new Font("Times New Roman", Font.BOLD, 22));
        additionalDetails.setBounds(290, 80, 400, 30);
        add(additionalDetails);

        JLabel religion = new JLabel("Religion : ");
        religion.setFont(new Font("Times New Roman", Font.BOLD, 20));
        religion.setBounds(100, 140, 150, 30);
        add(religion);

        String[] religionValues = {"Hindu", "Muslim", "Sikh", "Christian", "Other"};
        religionBox = new JComboBox(religionValues);
        religionBox.setFont(new Font("Times New Roman", Font.BOLD, 20));
        religionBox.setBackground(Color.WHITE);
        religionBox.setBounds(300, 140, 400, 30);
        add(religionBox);

        JLabel category = new JLabel("Category : ");
        category.setFont(new Font("Times New Roman", Font.BOLD, 20));
        category.setBounds(100, 200, 150, 30);
        add(category);

        String[] categoryValues = {"General", "OBC", "SC", "ST", "Other"};
        categoryBox = new JComboBox(categoryValues);
        categoryBox.setFont(new Font("Times New Roman", Font.BOLD, 20));
        categoryBox.setBackground(Color.WHITE);
        categoryBox.setBounds(300, 200, 400, 30);
        add(categoryBox);

        JLabel income = new JLabel("Income : ");
        income.setFont(new Font("Times New Roman", Font.BOLD, 20));
        income.setBounds(100, 260, 150, 30);
        add(income);

        String[] incomeValues = {"Null", "< 1,00,000", "< 2,50,000", "< 5,00,000", "< 10,00,000", "Upto 1 Cr+"};
        incomeBox = new JComboBox(incomeValues);
        incomeBox.setFont(new Font("Times New Roman", Font.BOLD, 20));
        incomeBox.setBackground(Color.WHITE);
        incomeBox.setBounds(300, 260, 400, 30);
        add(incomeBox);

        JLabel education = new JLabel("Educational");
        education.setFont(new Font("Times New Roman", Font.BOLD, 20));
        education.setBounds(100, 320, 150, 30);
        add(education);

        JLabel qualification = new JLabel("Qualification : ");
        qualification.setFont(new Font("Times New Roman", Font.BOLD, 20));
        qualification.setBounds(100, 340, 150, 30);
        add(qualification);

        String[] educationValues = {"Non-Graduation", "Graduate", "Post-Graduation", "Doctorate", "Others"};
        educationBox = new JComboBox(educationValues);
        educationBox.setFont(new Font("Times New Roman", Font.BOLD, 20));
        educationBox.setBackground(Color.WHITE);
        educationBox.setBounds(300, 330, 400, 30);
        add(educationBox);

        JLabel occupation = new JLabel("Occupation : ");
        occupation.setFont(new Font("Times New Roman", Font.BOLD, 20));
        occupation.setBounds(100, 410, 150, 30);
        add(occupation);

        String[] occupationValues = {"Salaried", "Self-Employed", "Business", "Student", "Retired", "Others"};
        occupationBox = new JComboBox(occupationValues);
        occupationBox.setFont(new Font("Times New Roman", Font.BOLD, 20));
        occupationBox.setBackground(Color.WHITE);
        occupationBox.setBounds(300, 410, 400, 30);
        add(occupationBox);

        JLabel pan = new JLabel("PAN Number : ");
        pan.setFont(new Font("Times New Roman", Font.BOLD, 20));
        pan.setBounds(100, 480, 150, 30);
        add(pan);

        panTextField = new JTextField();
        panTextField.setFont(new Font("Times New Roman", Font.BOLD, 20));
        panTextField.setBounds(300, 480, 400, 30);
        add(panTextField);

        JLabel aadhar = new JLabel("Aadhar Number : ");
        aadhar.setFont(new Font("Times New Roman", Font.BOLD, 20));
        aadhar.setBounds(100, 540, 200, 30);
        add(aadhar);

        aadharTextField = new JTextField();
        aadharTextField.setFont(new Font("Times New Roman", Font.BOLD, 20));
        aadharTextField.setBounds(300, 540, 400, 30);
        add(aadharTextField);

        JLabel seniorCitizen = new JLabel("Senior Citizen : ");
        seniorCitizen.setFont(new Font("Times New Roman", Font.BOLD, 20));
        seniorCitizen.setBounds(100, 600, 200, 30);
        add(seniorCitizen);

        syes = new JRadioButton("Yes");
        syes.setFont(new Font("Times New Roman", Font.BOLD, 20));
        syes.setBackground(Color.WHITE);
        syes.setBounds(300, 600, 100, 30);
        add(syes);

        sno = new JRadioButton("No");
        sno.setFont(new Font("Times New Roman", Font.BOLD, 20));
        sno.setBackground(Color.WHITE);
        sno.setBounds(450, 600, 100, 30);
        add(sno);

        ButtonGroup seniorGroup = new ButtonGroup();
        seniorGroup.add(syes);
        seniorGroup.add(sno);

        JLabel existingAccount = new JLabel("Existing Account : ");
        existingAccount.setFont(new Font("Times New Roman", Font.BOLD, 20));
        existingAccount.setBounds(100, 660, 200, 30);
        add(existingAccount);

        eyes = new JRadioButton("Yes");
        eyes.setFont(new Font("Times New Roman", Font.BOLD, 20));
        eyes.setBackground(Color.WHITE);
        eyes.setBounds(300, 660, 100, 30);
        add(eyes);

        eno = new JRadioButton("No");
        eno.setFont(new Font("Times New Roman", Font.BOLD, 20));
        eno.setBackground(Color.WHITE);
        eno.setBounds(450, 660, 100, 30);
        add(eno);

        ButtonGroup existingGroup = new ButtonGroup();
        existingGroup.add(eyes);
        existingGroup.add(eno);

        next = new JButton("Next");
        next.setFont(new Font("Raleway", Font.BOLD, 20));
        next.setBackground(Color.black);
        next.setForeground(Color.white);
        next.setBounds(620, 720, 80, 30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(Color.WHITE);
        setSize(850, 800);
        setLocation(350, 10);
        setLayout(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String religion = (String) religionBox.getSelectedItem();
        String category = (String) categoryBox.getSelectedItem();
        String income = (String) incomeBox.getSelectedItem();
        String education = (String) educationBox.getSelectedItem();
        String occupation = (String) occupationBox.getSelectedItem();
        String pan = panTextField.getText();
        String aadhar = aadharTextField.getText();

        String seniorCitizen = null;
        if (syes.isSelected()) {
            seniorCitizen = "Yes";
        } else if (sno.isSelected()) {
            seniorCitizen = "No";
        }

        String existingAccount = null;
        if (eyes.isSelected()) {
            existingAccount = "Yes";
        } else if (eno.isSelected()) {
            existingAccount = "No";
        }

        try {
            if(pan.equals("") || aadhar.equals("")){
                JOptionPane.showMessageDialog(null, "Please fill all required fields");
            } else {
                Conn c = new Conn();
                String query = "insert into signuptwo values('"+formno+"','"+religion+"','"+category+"','"+income+"','"+education+"','"+occupation+"','"+pan+"','"+aadhar+"','"+seniorCitizen+"','"+existingAccount+"')";
                c.s.executeUpdate(query);

                JOptionPane.showMessageDialog(null, "Details Submitted Successfully");

                setVisible(false);
                new SignupThree(formno).setVisible(true);
            }
        } catch(Exception e) {
            System.out.println(e);
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new SignUpTwo("");
    }
}
