import javax.swing.*;
import java.sql.*;

public class BookTicket extends JFrame {

    JTextField train, seat;

    BookTicket() {
        setTitle("Book");
        setSize(300, 200);
        setLayout(null);

        train = new JTextField();
        train.setBounds(100, 30, 150, 25);
        add(train);

        seat = new JTextField();
        seat.setBounds(100, 70, 150, 25);
        add(seat);

        JButton btn = new JButton("Book");
        btn.setBounds(100, 110, 100, 30);
        add(btn);

        btn.addActionListener(e -> book());

        setVisible(true);
    }

    void book() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(
                    "INSERT INTO bookings(user_id,train_id,seats_booked) VALUES(?,?,?)"
            );

            pst.setInt(1, Session.userId);
            pst.setInt(2, Integer.parseInt(train.getText()));
            pst.setInt(3, Integer.parseInt(seat.getText()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Booked!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
