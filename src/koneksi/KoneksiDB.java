package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class KoneksiDB {
    private static Connection koneksi;

    public static Connection getKoneksi() {
        if (koneksi == null) {
            try {
                String url = "jdbc:mysql://localhost:3306/db_inventaris";
                String user = "root";
                String pass = "";
                koneksi = DriverManager.getConnection(url, user, pass);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, 
                    "Koneksi Database Gagal: " + e.getMessage(), 
                    "Error Koneksi", JOptionPane.ERROR_MESSAGE);
            }
        }
        return koneksi;
    }
}
