package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {

    private static Connection conn;

    public static Connection getConnection() {
        try {
            // WAJIB: load driver SQLite
            Class.forName("org.sqlite.JDBC");

            // PAKAI PATH PALING AMAN
            String url = "jdbc:sqlite:db/mahasiswa.db";

            conn = DriverManager.getConnection(url);
            System.out.println("Koneksi SQLite berhasil");

        } catch (ClassNotFoundException e) {
            System.out.println("Driver SQLite tidak ditemukan: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
        return conn;
    }
}
