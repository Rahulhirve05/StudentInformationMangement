import java.awt.Color;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class Stddashboard extends JFrame {

    public Stddashboard(String username, String password) {

        setTitle("Student Dashboard");
        setSize(800, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Background
        getContentPane().setBackground(new Color(230, 240, 255));

        // Heading
        JLabel heading = new JLabel("STUDENT DASHBOARD");
        heading.setBounds(220, 20, 400, 40);
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(Color.BLUE);
        add(heading);

        // Profile Panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(40, 80, 700, 430);
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        add(panel);

        try {

            DBConnection db = new DBConnection();
            Connection con = db.getConnection();

            String query = "SELECT * FROM student WHERE student_id=? AND password=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                JLabel welcome = new JLabel("Welcome, " + rs.getString("full_name"));
                welcome.setBounds(20, 10, 400, 35);
                welcome.setFont(new Font("Arial", Font.BOLD, 22));
                welcome.setForeground(new Color(0, 102, 204));
                panel.add(welcome);

                int y = 60;

                panel.add(createLabel("Student ID :", 30, y));
                panel.add(createValue(String.valueOf(rs.getInt("student_id")), 200, y));

                y += 40;
                panel.add(createLabel("Full Name :", 30, y));
                panel.add(createValue(rs.getString("full_name"), 200, y));

                y += 40;
                panel.add(createLabel("Roll No :", 30, y));
                panel.add(createValue(String.valueOf(rs.getInt("roll_no")), 200, y));

                y += 40;
                panel.add(createLabel("Class :", 30, y));
                panel.add(createValue(rs.getString("class"), 200, y));

                y += 40;
                panel.add(createLabel("Division :", 30, y));
                panel.add(createValue(rs.getString("division"), 200, y));

                y += 40;
                panel.add(createLabel("Gender :", 30, y));
                panel.add(createValue(rs.getString("gender"), 200, y));

                y += 40;
                panel.add(createLabel("Date of Birth :", 30, y));
                panel.add(createValue(rs.getString("dob"), 200, y));

                y += 40;
                panel.add(createLabel("Mobile :", 30, y));
                panel.add(createValue(rs.getString("mobile"), 200, y));

                y += 40;
                panel.add(createLabel("Email :", 30, y));
                panel.add(createValue(rs.getString("email"), 200, y));

                y += 40;
                panel.add(createLabel("Address :", 30, y));
                panel.add(createValue(rs.getString("address"), 200, y));

            } else {
                JOptionPane.showMessageDialog(this, "Invalid Student ID or Password.");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, e.getMessage());
        }

        setVisible(true);
    }

    // Label
    private JLabel createLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 150, 30);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        return label;
    }

    // Value
    private JLabel createValue(String text, int x, int y) {
        JLabel value = new JLabel(text);
        value.setBounds(x, y, 400, 30);
        value.setFont(new Font("Arial", Font.PLAIN, 18));
        value.setForeground(Color.DARK_GRAY);
        return value;
    }
}