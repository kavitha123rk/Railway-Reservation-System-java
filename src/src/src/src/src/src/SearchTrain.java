import javax.swing.*;
import java.sql.*;

public class SearchTrain extends JFrame {

    JTextArea area;

    SearchTrain() {
        setTitle("Trains");
        setSize(400, 300);

        area = new JTextArea();
        add(new JScrollPane(area));

        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM trains");

            while (rs.next()) {
                area.append(
                        rs.getInt(1) + " " +
                        rs.getString(2) + " " +
                        rs.getString(3) + " -> " +
                        rs.getString(4) + "\n"
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        setVisible(true);
    }
}
