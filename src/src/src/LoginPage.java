import javax.swing.*;
import java.sql.*;

public class LoginPage extends JFrame {

    JTextField user;
    JPasswordField pass;

    LoginPage() {
        setTitle("Login");
        setSize(300, 250);
        setLayout(null);

        user = new JTextField();
        user.setBounds(100, 30, 150, 25);
        add(user);

        pass = new JPasswordField();
        pass.setBounds(100, 70, 150, 25);
        add(pass);

        JButton login = new JButton("Login");
        login.setBounds(40, 130, 100, 30);
        add(login);

        JButton reg = new JButton("Register");
        reg.setBounds(150, 130, 100, 30);
        add(reg);

        login.addActionListener(e -> loginUser());
        reg.addActionListener(e -> new RegisterPage());

        setVisible(true);
    }

    void loginUser() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(
                "SELECT * FROM users WHERE username=? AND password=?"
            );
            pst.setString(1, user.getText());
            pst.setString(2, new String(pass.getPassword()));

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                Session.userId = rs.getInt("user_id");
                new Dashboard();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}
