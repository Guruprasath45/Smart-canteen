import javax.swing.*;
import java.awt.*;

public class CanteenGUI extends JFrame {
    JTextField t1 = new JTextField(), t2 = new JTextField(), t3 = new JTextField(), t4 = new JTextField();
    JTable table = new JTable();
    JScrollPane sp = new JScrollPane(table);
    CanteenDAO dao = new CanteenDAO();

    public CanteenGUI() {
        setTitle("Smart Canteen Management");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(245, 248, 255));

        JLabel title = new JLabel("Smart Canteen Management", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(new Color(255, 102, 102));
        title.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel p = new JPanel(new GridLayout(5, 2, 10, 10));
        p.setBackground(new Color(255, 245, 238));
        p.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel l1 = new JLabel("Order ID");
        JLabel l2 = new JLabel("Item Name");
        JLabel l3 = new JLabel("Quantity");
        JLabel l4 = new JLabel("Amount");
        for (JLabel l : new JLabel[]{l1, l2, l3, l4}) {
            l.setFont(new Font("Arial", Font.BOLD, 16));
            l.setForeground(new Color(102, 51, 153));
        }

        for (JTextField t : new JTextField[]{t1, t2, t3, t4}) {
            t.setFont(new Font("Arial", Font.PLAIN, 15));
            t.setBackground(Color.WHITE);
            t.setBorder(BorderFactory.createLineBorder(new Color(255, 153, 102), 2));
        }

        p.add(l1); p.add(t1);
        p.add(l2); p.add(t2);
        p.add(l3); p.add(t3);
        p.add(l4); p.add(t4);

        JButton add = new JButton("Add"), up = new JButton("Update"), del = new JButton("Delete"), view = new JButton("View");
        styleBtn(add, new Color(46, 204, 113));
        styleBtn(up, new Color(52, 152, 219));
        styleBtn(del, new Color(231, 76, 60));
        styleBtn(view, new Color(241, 196, 15));

        JPanel bp = new JPanel();
        bp.setBackground(new Color(255, 245, 238));
        bp.add(add); bp.add(up); bp.add(del); bp.add(view);
        p.add(bp);

        table.setRowHeight(24);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(102, 153, 255));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionBackground(new Color(255, 204, 153));
        sp.setPreferredSize(new Dimension(760, 220));
        sp.setVisible(false);

        add(title, BorderLayout.NORTH);
        add(p, BorderLayout.CENTER);
        add(sp, BorderLayout.SOUTH);

        add.addActionListener(e -> run(() -> dao.add(t2.getText(), Integer.parseInt(t3.getText()), Double.parseDouble(t4.getText()))));
        up.addActionListener(e -> run(() -> dao.update(Integer.parseInt(t1.getText()), t2.getText(), Integer.parseInt(t3.getText()), Double.parseDouble(t4.getText()))));
        del.addActionListener(e -> run(() -> dao.delete(Integer.parseInt(t1.getText()))));
        view.addActionListener(e -> {
            load();
            sp.setVisible(true);
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            int r = table.getSelectedRow();
            if (r >= 0) {
                t1.setText(table.getValueAt(r, 0).toString());
                t2.setText(table.getValueAt(r, 1).toString());
                t3.setText(table.getValueAt(r, 2).toString());
                t4.setText(table.getValueAt(r, 3).toString());
            }
        });
    }

    void run(Task task) {
        try {
            task.go();
            load();
            clear();
            JOptionPane.showMessageDialog(this, "Success");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    void load() {
        try {
            table.setModel(dao.getData());
            if (table.getColumnModel().getColumnCount() > 0) {
                table.getColumnModel().getColumn(0).setPreferredWidth(60);
                table.getColumnModel().getColumn(1).setPreferredWidth(260);
                table.getColumnModel().getColumn(2).setPreferredWidth(100);
                table.getColumnModel().getColumn(3).setPreferredWidth(120);
            }
        }
        catch (Exception e) { JOptionPane.showMessageDialog(this, e.getMessage()); }
    }

    void clear() { t1.setText(""); t2.setText(""); t3.setText(""); t4.setText(""); }

    void styleBtn(JButton b, Color c) {
        b.setBackground(c);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Arial", Font.BOLD, 14));
        b.setFocusPainted(false);
    }

    interface Task { void go() throws Exception; }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CanteenGUI().setVisible(true));
    }
}
