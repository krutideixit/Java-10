import java.sql.*;
import java.util.*;

public class MenuItemDAO {

    public void insert(MenuItem item) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "INSERT INTO MenuItem(name, price, restaurant_id) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, item.getName());
        ps.setDouble(2, item.getPrice());
        ps.setInt(3, item.getRestaurantId());
        ps.executeUpdate();
        con.close();
    }

    public List<MenuItem> getAll() throws Exception {
        List<MenuItem> list = new ArrayList<>();
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM MenuItem");

        while (rs.next()) {
            list.add(new MenuItem(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getInt("restaurant_id")
            ));
        }

        con.close();
        return list;
    }

    public void update(MenuItem item) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "UPDATE MenuItem SET name=?, price=? WHERE id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, item.getName());
        ps.setDouble(2, item.getPrice());
        ps.setInt(3, item.getId());
        ps.executeUpdate();
        con.close();
    }

    public void delete(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("DELETE FROM MenuItem WHERE id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}