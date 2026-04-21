import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class CanteenDAO {
    public void add(String item, int qty, double amt) throws Exception {
        String q = "insert into orders(item_name,quantity,amount) values(?,?,?)";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(q)) {
            p.setString(1, item); p.setInt(2, qty); p.setDouble(3, amt); p.executeUpdate();
        }
    }

    public void update(int id, String item, int qty, double amt) throws Exception {
        String q = "update orders set item_name=?, quantity=?, amount=? where id=?";
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement(q)) {
            p.setString(1, item); p.setInt(2, qty); p.setDouble(3, amt); p.setInt(4, id); p.executeUpdate();
        }
    }

    public void delete(int id) throws Exception {
        try (Connection c = DBConnection.getConnection(); PreparedStatement p = c.prepareStatement("delete from orders where id=?")) {
            p.setInt(1, id); p.executeUpdate();
        }
    }

    public DefaultTableModel getData() throws Exception {
        DefaultTableModel m = new DefaultTableModel(new String[]{"ID", "Item", "Qty", "Amount"}, 0);
        try (Connection c = DBConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery("select * from orders")) {
            while (r.next()) m.addRow(new Object[]{r.getInt(1), r.getString(2), r.getInt(3), r.getDouble(4)});
        }
        return m;
    }
}
