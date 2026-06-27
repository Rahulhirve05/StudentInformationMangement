import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Login extends JFrame implements ActionListener {

    JLabel stdid, pass;
    JTextField stdidField;
    JPasswordField pass1;

    JButton login;

    public Login() {

        setTitle("Login");
        setLayout(null);
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lbl = new JLabel("Login Page");
        lbl.setBounds(180, 20, 150, 30);
        add(lbl);

        stdid = new JLabel("Student Id:");
        stdid.setBounds(80, 80, 120, 25);
        add(stdid);

        stdidField = new JTextField();
        stdidField.setBounds(220, 80, 180, 25);
        add(stdidField);

        pass = new JLabel("Password:");
        pass.setBounds(80, 130, 120, 25);
        add(pass);

        pass1 = new JPasswordField();
        pass1.setBounds(220, 130, 180, 25);
        add(pass1);

        login=new JButton("LOGIN");
        login.setBounds(170, 200, 120, 50);
        login.addActionListener(this);
        add(login);

        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e){
        String id = stdidField.getText();
String password = new String(pass1.getPassword());

try {

    DBConnection db = new DBConnection();
    Connection con = db.getConnection();

    String sql = "SELECT * FROM student WHERE student_id = ? AND password = ?";

    PreparedStatement ps = con.prepareStatement(sql);

    ps.setString(1, id);
    ps.setString(2, password);

    ResultSet rs = ps.executeQuery();

    if (rs.next()) {

        JOptionPane.showMessageDialog(this, "Login Successful");

        dispose();
        new Stddashboard(id,password);

    } else {

        JOptionPane.showMessageDialog(this,
                "Invalid Student ID or Password");
    }

    rs.close();
    ps.close();
    con.close();

} catch (Exception ex) {

    JOptionPane.showMessageDialog(this, ex.getMessage());
}

    }    
}