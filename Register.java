import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Register extends JFrame implements  ActionListener {
     
    JFrame frame;

    JLabel name, rollno, div, class1, stdid,pass1;
    JTextField nameField, rollnoField, divField, classField, stdidField;

    JPasswordField passField;

    JButton btnreg;

    public Register() throws HeadlessException {

        frame = new JFrame("Student Management Registration");
        frame.setLayout(null);
        frame.setSize(600, 600);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Name
        name = new JLabel("Full Name:");
        name.setBounds(50, 40, 100, 25);
        frame.add(name);

        nameField = new JTextField();
        nameField.setBounds(180, 40, 200, 25);
        frame.add(nameField);

        // Roll Number
        rollno = new JLabel("Roll No:");
        rollno.setBounds(50, 80, 100, 25);
        frame.add(rollno);

        rollnoField = new JTextField();
        rollnoField.setBounds(180, 80, 200, 25);
        frame.add(rollnoField);

        // Division
        div = new JLabel("Division:");
        div.setBounds(50, 120, 100, 25);
        frame.add(div);

        divField = new JTextField();
        divField.setBounds(180, 120, 200, 25);
        frame.add(divField);

        // Class
        class1 = new JLabel("Class:");
        class1.setBounds(50, 160, 100, 25);
        frame.add(class1);

        classField = new JTextField();
        classField.setBounds(180, 160, 200, 25);
        frame.add(classField);

        // Student ID
        stdid = new JLabel("Student ID:");
        stdid.setBounds(50, 200, 100, 25);
        frame.add(stdid);

        stdidField = new JTextField();
        stdidField.setBounds(180, 200, 200, 25);
        frame.add(stdidField);

        pass1=new JLabel("Set Password: ");
        pass1.setBounds(50, 240, 100, 25);
        frame.add(pass1);

        passField=new JPasswordField();
        passField.setBounds(180, 240, 200, 25);
        frame.add(passField);

        // Register Button
        btnreg = new JButton("Register");
        btnreg.setBounds(180, 350, 120, 35);
        btnreg.addActionListener(this);
        frame.add(btnreg);

        frame.setVisible(true);
    }

   
    @Override
    public void actionPerformed(ActionEvent e) {

    if (e.getSource() == btnreg) {

        if (nameField.getText().isEmpty() ||
            rollnoField.getText().isEmpty() ||
            divField.getText().isEmpty() ||
            classField.getText().isEmpty() ||
            stdidField.getText().isEmpty()) {

            JOptionPane.showMessageDialog(frame,
                    "Please fill all fields.");
            return;
        }
        String name = nameField.getText();
        String roll = rollnoField.getText();
        String division = divField.getText();
        String cls = classField.getText();
        String id = stdidField.getText();
        String pass3=new String(passField.getPassword());

        try {

            DBConnection db = new DBConnection();
            Connection con = db.getConnection();

            String sql = "INSERT INTO student "
                    + "(student_id, full_name, roll_no, class, division,password) "
                    + "VALUES (?, ?, ?, ?, ?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, id);
            ps.setString(2, name);
            ps.setString(3, roll);
            ps.setString(4, cls);
            ps.setString(5, division);
            ps.setString(6, pass3);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                JOptionPane.showMessageDialog(frame,
                        "Student Registered Successfully.");
                frame.dispose();
                new Login();
                

                nameField.setText("");
                rollnoField.setText("");
                divField.setText("");
                classField.setText("");
                stdidField.setText("");
                passField.setText("");
            }

            ps.close();
            con.close();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(frame,
                    ex.getMessage());
        }

        


       
    }
}
}

    