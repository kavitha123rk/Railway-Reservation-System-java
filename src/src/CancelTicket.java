import javax.swing.*;
import java.sql.*;

public class CancelTicket extends JFrame {

    JTextField id;

    CancelTicket() {
        setTitle("Cancel");
        setSize(300, 200);
        setLayout(null);

        id = new JTextField();
        id.setBounds(100, 30, 150, 25);
        add(id);

        JButton btn = new JButton("Cancel");
        btn.setBounds(100, 80, 100, 30);
        add(btn);

        btn.addActionListener(e -> cancel());

        setVisible(true);
    }

    void cancel() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(
                    "DELETE FROM bookings WHERE booking_id=? AND user_id=?"
            );

            pst.setInt(1, Integer.parseInt(id.getText()));
            pst.setInt(2, Session.userId);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Cancelled!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
