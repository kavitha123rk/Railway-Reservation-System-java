import javax.swing.*;
import java.sql.*;

public class RegisterPage extends JFrame {

    JTextField user;
    JPasswordField pass;

    RegisterPage() {
        setTitle("Register");
        setSize(300, 200);
        setLayout(null);

        user = new JTextField();
        user.setBounds(100, 30, 150, 25);
        add(user);

        pass = new JPasswordField();
        pass.setBounds(100, 70, 150, 25);
        add(pass);

        JButton reg = new JButton("Register");
        reg.setBounds(100, 110, 100, 30);
        add(reg);

        reg.addActionListener(e -> register());

        setVisible(true);
    }

    void register() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(
                "INSERT INTO users(username,password) VALUES(?,?)"
            );
            pst.setString(1, user.getText());
            pst.setString(2, new String(pass.getPassword()));

            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Registered");
            dispose();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
