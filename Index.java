

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Index extends JFrame implements ActionListener {

    JFrame frame;
    JButton btnreg, btnlog;
    JLabel header;

    public Index() {

        frame = new JFrame("Student Management System");
        frame.setLayout(null);
        frame.setSize(700, 500);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Heading
        header = new JLabel("STUDENT MANAGEMENT SYSTEM");
        header.setBounds(140, 40, 450, 40);
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setForeground(Color.BLUE);
        frame.add(header);

        // Register Button
        btnreg = new JButton("REGISTER");
        btnreg.setBounds(170, 180, 150, 45);
        btnreg.addActionListener(this);
        frame.add(btnreg);

        // Login Button
        btnlog = new JButton("LOGIN");
        btnlog.setBounds(400, 180, 150, 45);
        btnlog.addActionListener(this);
        frame.add(btnlog);

        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnreg) {
            frame.dispose();
            new Register();
        }
        else if(e.getSource()==btnlog){
            frame.dispose();
            new Login();
        }

        
    }

    public static void main(String[] args) {
        new Index();
    }
}