package service;

import model.Rental;
import utill.DBConnection;

import java.sql.*;

public class RentalService implements CrudService {

    private Connection conn = DBConnection.getConnection();

    @Override
    public void create(Rental r) {
        try {
            String sql = "INSERT INTO rental " +
                    "(kode, nama, no_hp, alamat, jenis, tarif, waktu_mulai, jam, total) " +
                    "VALUES (?,?,?,?,?,?,?,0,0)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, r.getKode());
            ps.setString(2, r.getNama());
            ps.setString(3, r.getNoHp());
            ps.setString(4, r.getAlamat());
            ps.setString(5, r.getJenis().toUpperCase());
            ps.setInt(6, r.getTarif());
            ps.setTimestamp(7, new Timestamp(System.currentTimeMillis()));

            ps.executeUpdate();
            System.out.println("Rental berhasil dicatat");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void read() {
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM rental");

            while (rs.next()) {
                System.out.println(
                        rs.getString("nama") + " | " +
                        rs.getString("jenis") + " | " +
                        rs.getInt("jam") + " jam | Rp " +
                        rs.getInt("total")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(String kode, int jam) {
        try {
            String sql = "UPDATE rental SET jam=?, total=tarif*? WHERE kode=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, jam);
            ps.setInt(2, jam);
            ps.setString(3, kode);

            int hasil = ps.executeUpdate();

            if (hasil > 0)
                System.out.println("Rental selesai");
            else
                System.out.println("Kode tidak ditemukan");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(String kode) {
        try {
            String sql = "DELETE FROM rental WHERE kode=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, kode);
            ps.executeUpdate();
            System.out.println("Data rental dihapus");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void updateDataPenyewa(String kode, String nama, String noHp, String alamat) {
    try {
        String sql = "UPDATE rental SET nama=?, no_hp=?, alamat=? WHERE kode=?";
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, nama);
        ps.setString(2, noHp);
        ps.setString(3, alamat);
        ps.setString(4, kode);

        int hasil = ps.executeUpdate();

        if (hasil > 0) {
            System.out.println("Data penyewa berhasil diperbarui");
        } else {
            System.out.println("Kode transaksi tidak ditemukan");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

}
