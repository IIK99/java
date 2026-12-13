package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author IIK
 */
public class Koneksi {

    private static final String URL = "jdbc:mysql://localhost:3306/UAS_241011750073?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "Ikmal.1099";

    private static Connection koneksi;

    public static Connection getConnection() {
        try {
            if (koneksi == null || koneksi.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                koneksi = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    "Driver JDBC MySQL tidak ditemukan!\nPastikan MySQL Connector/J sudah ditambahkan ke Libraries.\nDetail: " + e.getMessage(),
                    "Error Driver",
                    JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Gagal terhubung ke database UAS_241011750073!\nPastikan MySQL aktif dan database sudah dibuat.\nDetail: " + e.getMessage(),
                    "Error Koneksi Database",
                    JOptionPane.ERROR_MESSAGE);
        }
        return koneksi;
    }
}
