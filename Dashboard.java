

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class Dashboard extends JFrame implements ActionListener {

    JLabel title;

    JButton addStudent;
    JButton viewStudent;
    JButton logout;

    JTable table;
    DefaultTableModel model;
    JScrollPane scrollPane;

    public Dashboard() {

        setTitle("Student Management Dashboard");
        setLayout(null);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        title = new JLabel("STUDENT MANAGEMENT SYSTEM");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(220, 20, 500, 30);
        add(title);

        addStudent = new JButton("Add Student");
        addStudent.setBounds(60, 80, 150, 40);
        addStudent.addActionListener(this);
        add(addStudent);

        viewStudent = new JButton("View Students");
        viewStudent.setBounds(250, 80, 150, 40);
        viewStudent.addActionListener(this);
        add(viewStudent);

        logout = new JButton("Logout");
        logout.setBounds(440, 80, 150, 40);
        logout.addActionListener(this);
        add(logout);

        model = new DefaultTableModel();

        model.addColumn("Student ID");
        model.addColumn("Name");
        model.addColumn("Roll No");
        model.addColumn("Class");
        model.addColumn("Division");

        table = new JTable(model);

        scrollPane = new JScrollPane(table);
        scrollPane.setBounds(40, 150, 800, 350);

        add(scrollPane);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addStudent) {

            dispose();
            new Register();

        }

        else if (e.getSource() == viewStudent) {

            loadStudentData();

        }

        else if (e.getSource() == logout) {

            dispose();
            new Login();

        }

    }

    private void loadStudentData() {

        model.setRowCount(0);

        try {

            DBConnection db = new DBConnection();
            Connection con = db.getConnection();

            String sql = "SELECT * FROM student";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[] {

                        rs.getInt("student_id"),
                        rs.getString("full_name"),
                        rs.getInt("roll_no"),
                        rs.getString("class"),
                        rs.getString("division")

                });

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception ex) {

            ex.printStackTrace();

        }

    }

    public static void main(String[] args) {

        new Dashboard();

    }

}