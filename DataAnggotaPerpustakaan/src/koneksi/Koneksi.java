package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * Kelas utilitas untuk mengelola koneksi database MySQL (db_perpustakaan).
 */
public class Koneksi {

    private static final String URL = "jdbc:mysql://localhost:3306/db_perpustakaan?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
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
                    "Driver JDBC MySQL tidak ditemukan!\nPastikan MySQL Connector/J sudah ditambahkan ke Libraries project.\nDetail: " + e.getMessage(),
                    "Kesalahan Driver Database",
                    JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Gagal terhubung ke database MySQL (db_perpustakaan)!\nPastikan layanan MySQL aktif dan database sudah dibuat.\nDetail: " + e.getMessage(),
                    "Kesalahan Koneksi Database",
                    JOptionPane.ERROR_MESSAGE);
        }
        return koneksi;
    }
}
