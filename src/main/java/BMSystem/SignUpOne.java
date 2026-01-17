package BMSystem;
import javax.swing.*;
import java.awt.*;
import java.nio.channels.ScatteringByteChannel;
import java.util.Random;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

public class SignUpOne extends JFrame implements ActionListener{

    long random;
    JTextField nameTextField, fnameTextField,emailTextField,addressTextField,cityTextField,pinTextField,stateTextField,pincodeTextField;
    JButton next;
    JRadioButton male,female,unmarried,married;
    JDateChooser dobTextField;

    SignUpOne() {
        Random ran = new Random();
        random = Math.abs((ran.nextLong() % 9000L) + 1000L);


        JLabel formno = new JLabel("APPLICATION FORM NO : " + random);
        formno.setFont(new Font("Times New Roman", Font.BOLD, 38));
        formno.setBounds(140, 20, 600, 40);
        add(formno);

        JLabel personalDetails = new JLabel("Page 1 : Personal Details ");
        personalDetails.setFont(new Font("Times New Roman", Font.BOLD, 22));
        personalDetails.setBounds(290, 80, 400, 30);
        add(personalDetails);

        JLabel name = new JLabel("Name : ");
        name.setFont(new Font("Times New Roman", Font.BOLD, 20));
        name.setBounds(100, 140, 100, 30);
        add(name);

        nameTextField = new JTextField();
        nameTextField.setFont(new Font("Times New Roman", Font.BOLD, 20));
        nameTextField.setBounds(300, 140, 400, 30);
        add(nameTextField);


        JLabel fname = new JLabel("Father's Name : ");
        fname.setFont(new Font("Times New Roman", Font.BOLD, 20));
        fname.setBounds(100, 200, 150, 30);
        add(fname);

        fnameTextField = new JTextField();
        fnameTextField.setFont(new Font("Times New Roman", Font.BOLD, 20));
        fnameTextField.setBounds(300, 200, 400, 30);
        add(fnameTextField);

        JLabel dob = new JLabel("Date Of Birth : ");
        dob.setFont(new Font("Times New Roman", Font.BOLD, 20));
        dob.setBounds(100, 260, 150, 30);
        add(dob);

        dobTextField = new JDateChooser();
        dobTextField.setBounds(300, 260, 400, 30);
        dobTextField.setForeground(Color.RED);
        add(dobTextField);

        JLabel gender = new JLabel("Gender : ");
        gender.setFont(new Font("Times New Roman", Font.BOLD, 20));
        gender.setBounds(100, 320, 150, 30);
        add(gender);

        male = new JRadioButton("Male");
        male.setFont(new Font("Times New Roman", Font.BOLD, 20));
        male.setBounds(300, 320, 150, 30);
        add(male);
        female = new JRadioButton("Female");
        female.setFont(new Font("Times New Roman", Font.BOLD, 20));
        female.setBounds(500, 320, 150, 30);
        add(female);

        ButtonGroup buttonGroup = new ButtonGroup();
        buttonGroup.add(male);
        buttonGroup.add(female);

        JLabel email = new JLabel("Email : ");
        email.setFont(new Font("Times New Roman", Font.BOLD, 20));
        email.setBounds(100, 380, 150, 30);
        add(email);

        emailTextField = new JTextField();
        emailTextField.setFont(new Font("Times New Roman", Font.BOLD, 20));
        emailTextField.setBounds(300, 380, 400, 30);
        add(emailTextField);

        JLabel marital = new JLabel("Marital Status : ");
        marital.setFont(new Font("Times New Roman", Font.BOLD, 20));
        marital.setBounds(100, 440, 150, 30);
        add(marital);

        married = new JRadioButton("Married");
        married.setFont(new Font("Times New Roman", Font.BOLD, 20));
        married.setBounds(300, 440, 150, 30);
        add(married);
        unmarried = new JRadioButton("Unmarried");
        unmarried.setFont(new Font("Times New Roman", Font.BOLD, 20));
        unmarried.setBounds(500, 440, 150, 30);
        add(unmarried);

        ButtonGroup buttonGroup1 = new ButtonGroup();
        buttonGroup1.add(married);
        buttonGroup1.add(unmarried);

        JLabel address = new JLabel("Address : ");
        address.setFont(new Font("Times New Roman", Font.BOLD, 20));
        address.setBounds(100, 500, 150, 30);
        add(address);

        addressTextField = new JTextField();
        addressTextField.setFont(new Font("Times New Roman", Font.BOLD, 20));
        addressTextField.setBounds(300, 500, 400, 30);
        add(addressTextField);

        JLabel city = new JLabel("City : ");
        city.setFont(new Font("Times New Roman", Font.BOLD, 20));
        city.setBounds(100, 560, 150, 30);
        add(city);

        cityTextField = new JTextField();
        cityTextField.setFont(new Font("Times New Roman", Font.BOLD, 20));
        cityTextField.setBounds(300, 560, 400, 30);
        add(cityTextField);

        JLabel state = new JLabel("State : ");
        state.setFont(new Font("Times New Roman", Font.BOLD, 20));
        state.setBounds(100, 620, 150, 30);
        add(state);

        stateTextField = new JTextField();
        stateTextField.setFont(new Font("Times New Roman", Font.BOLD, 20));
        stateTextField.setBounds(300, 620, 400, 30);
        add(stateTextField);

        JLabel pincode = new JLabel("Pincode : ");
        pincode.setFont(new Font("Times New Roman", Font.BOLD, 20));
        pincode.setBounds(100, 680, 150, 30);
        add(pincode);

        pincodeTextField = new JTextField();
        pincodeTextField.setFont(new Font("Times New Roman", Font.BOLD, 20));
        pincodeTextField.setBounds(300, 680, 400, 30);
        add(pincodeTextField);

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
    public void actionPerformed(ActionEvent ae)
    {
        String formno=""+random;
        String name=nameTextField.getText();
        String fname=fnameTextField.getText();
        String dob=((JTextField) dobTextField.getDateEditor().getUiComponent()).getText();
        String gender=null;
        if (male.isSelected()){
            gender="Male";
        }
        else if (female.isSelected()){
            gender="Female";
        }
        String email=emailTextField.getText();
        String marital=null;
        if(married.isSelected()){
            marital="Married";
        }
        else if(unmarried.isSelected()){
            marital="Unmarried";
        }
        String address=addressTextField.getText();
        String city=cityTextField.getText();
        String state=stateTextField.getText();
        String pincode=pincodeTextField.getText();


        try{
            if (name.equals("")){
                JOptionPane.showMessageDialog(null, "Please enter your name");
            }else {
                Conn c =new Conn();
                String query = "insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+marital+"','"+address+"','"+pincode+"')";
                c.s.executeUpdate(query);

                setVisible(false);
                new SignUpTwo(formno).setVisible(true);
            }
        }catch(Exception e){
            System.out.println(e);
        }


    }
    public static void main(String[] args) {
        new SignUpOne();
    }
}
