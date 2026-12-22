
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RuanganDAO {

    private String url = "jdbc:mysql://localhost:3306/lumina";
    private String user = "root";
    private String pass = "";

    // Membuat koneksi database
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }

    // READ: Mengambil data ruangan
    public List<Object[]> tampilkanData() throws SQLException {

        List<Object[]> data = new ArrayList<>();

        String sql = "SELECT * FROM Ruangan_Studio";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                data.add(new Object[]{
                    rs.getString("id_ruangan"),
                    rs.getString("nama_ruangan"),
                    rs.getObject("kapasitas"),
                    rs.getString("status")
                });
            }
        }

        return data;
    }

    // CREATE: Menambahkan data ruangan
    public void tambahData(String id, String nama,
                           int kapasitas, String status)
                           throws SQLException {

        String sql = "INSERT INTO Ruangan_Studio "
                   + "(id_ruangan, nama_ruangan, kapasitas, status) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection conn = getConnection()) {

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, id);
                ps.setString(2, nama);
                ps.setInt(3, kapasitas);
                ps.setString(4, status);

                ps.executeUpdate();

                conn.commit();

            } catch (SQLException e) {

                conn.rollback();
                throw e;
            }
        }
    }

    // UPDATE: Mengubah data ruangan
    public int ubahData(String id, String nama,
                        int kapasitas, String status)
                        throws SQLException {

        String sql = "UPDATE Ruangan_Studio "
                   + "SET nama_ruangan=?, kapasitas=?, status=? "
                   + "WHERE id_ruangan=?";

        try (Connection conn = getConnection()) {

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, nama);
                ps.setInt(2, kapasitas);
                ps.setString(3, status);
                ps.setString(4, id);

                int hasil = ps.executeUpdate();

                conn.commit();

                return hasil;

            } catch (SQLException e) {

                conn.rollback();
                throw e;
            }
        }
    }

    // DELETE: Menghapus data ruangan
    public int hapusData(String id) throws SQLException {

        String sql = "DELETE FROM Ruangan_Studio WHERE id_ruangan=?";

        try (Connection conn = getConnection()) {

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, id);

                int hasil = ps.executeUpdate();

                conn.commit();

                return hasil;

            } catch (SQLException e) {

                conn.rollback();
                throw e;
            }
        }
    }
}
