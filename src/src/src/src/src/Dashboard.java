import javax.swing.*;

public class Dashboard extends JFrame {

    Dashboard() {
        setTitle("Dashboard");
        setSize(400, 300);
        setLayout(null);

        JButton s = new JButton("Search");
        s.setBounds(100, 30, 200, 30);
        add(s);

        JButton b = new JButton("Book");
        b.setBounds(100, 80, 200, 30);
        add(b);

        JButton c = new JButton("Cancel");
        c.setBounds(100, 130, 200, 30);
        add(c);

        s.addActionListener(e -> new SearchTrain());
        b.addActionListener(e -> new BookTicket());
        c.addActionListener(e -> new CancelTicket());

        setVisible(true);
    }
}
