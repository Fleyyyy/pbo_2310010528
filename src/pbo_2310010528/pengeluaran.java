/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_2310010528;

import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author USER
 */
public class pengeluaran {
    private String database = "pbo_2310010528";
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/" + database;
    public Connection koneksidb;
    public String var_kd_pengeluaran, var_tanggal, var_jumlah = null;
    public boolean validasi = false;
    
    public pengeluaran() {
        try {
            Driver driverkoneksi = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverkoneksi);
            koneksidb = DriverManager.getConnection(url, username, password);
            System.out.println("Berhasil koneksi ke database");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Terjadi error:\n" + e.getMessage());
        }
    }
    
    public void loadData(JTable tabel, String sql) {
        try {
            Statement perintah = koneksidb.createStatement();
            ResultSet ds = perintah.executeQuery(sql);
            ResultSetMetaData data = ds.getMetaData();
            int kolom = data.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();
            
            model.addColumn("Kode Detail 2");
            model.addColumn("Kode Pengeluaran");
            model.addColumn("Tanggal Pengeluaran");
            model.addColumn("Jumlah Pengeluaran");
            
            model.getDataVector().clear();
            model.fireTableDataChanged();
            
            while (ds.next()) {
                Object[] baris = new Object[kolom];
                for (int j = 1; j <= kolom; j++) {
                    baris[j - 1] = ds.getObject(j);
                }
                model.addRow(baris);
            }
            tabel.setModel(model);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error load data: " + e.getMessage());
        }
    }
    
    // Simpan data menggunakan Statement (STS)
    public void simpanPengeluaranSTS(String kode_detail2, String kd_pengeluaran, String tgl, String jml) {
        try {
            String sql = "INSERT INTO pengeluaran (kode_detail2, kd_pengeluaran, tanggal_pengeluaran, jumlah_pengeluaran) "
                    + "VALUES ('" + kode_detail2 + "', '" + kd_pengeluaran + "', '" + tgl + "', '" + jml + "')";
            String checkPrimary = "SELECT * FROM pengeluaran WHERE kode_detail2='" + kode_detail2 + "'";
            Statement checkdata = koneksidb.createStatement();
            ResultSet data = checkdata.executeQuery(checkPrimary);
            
            if (data.next()) {
                String isi = "\nKode Pengeluaran: " + data.getString("kd_pengeluaran") +
                        "\nTanggal: " + data.getString("tanggal_pengeluaran") +
                        "\nJumlah: " + data.getString("jumlah_pengeluaran");
                JOptionPane.showMessageDialog(null, "Kode Detail 2 sudah terdaftar" + isi);
                
                this.validasi = true;
                this.var_kd_pengeluaran = data.getString("kd_pengeluaran");
                this.var_tanggal = data.getString("tanggal_pengeluaran");
                this.var_jumlah = data.getString("jumlah_pengeluaran");
            } else {
                Statement perintah = koneksidb.createStatement();
                perintah.execute(sql);
                JOptionPane.showMessageDialog(null, "Berhasil disimpan");
                
                this.validasi = false;
                this.var_kd_pengeluaran = null;
                this.var_tanggal = null;
                this.var_jumlah = null;
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Simpan data menggunakan PreparedStatement (PST)
    public void simpanPengeluaranPST(String kode_detail2, String kd_pengeluaran, String tgl, String jml) {
        try {
            String sql = "INSERT INTO pengeluaran (kode_detail2, kd_pengeluaran, tanggal_pengeluaran, jumlah_pengeluaran) VALUES (?, ?, ?, ?)";
            String checkPrimary = "SELECT * FROM pengeluaran WHERE kode_detail2='" + kode_detail2 + "'";
            Statement checkdata = koneksidb.createStatement();
            ResultSet data = checkdata.executeQuery(checkPrimary);
            
            if (data.next()) {
                String isi = "\nKode Pengeluaran: " + data.getString("kd_pengeluaran") +
                        "\nTanggal: " + data.getString("tanggal_pengeluaran") +
                        "\nJumlah: " + data.getString("jumlah_pengeluaran");
                JOptionPane.showMessageDialog(null, "Kode Detail 2 sudah terdaftar" + isi);
                
                this.validasi = true;
                this.var_kd_pengeluaran = data.getString("kd_pengeluaran");
                this.var_tanggal = data.getString("tanggal_pengeluaran");
                this.var_jumlah = data.getString("jumlah_pengeluaran");
            } else {
                PreparedStatement perintah = koneksidb.prepareStatement(sql);
                perintah.setString(1, kode_detail2);
                perintah.setString(2, kd_pengeluaran);
                perintah.setString(3, tgl);
                perintah.setString(4, jml);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "Berhasil disimpan");
                
                this.validasi = false;
                this.var_kd_pengeluaran = null;
                this.var_tanggal = null;
                this.var_jumlah = null;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Update data menggunakan Statement (STS)
    public void ubahPengeluaranSTS(String kode_detail2, String kd_pengeluaran, String tgl, String jml) {
        try {
            String sqlUbah = "UPDATE pengeluaran SET "
                    + "kd_pengeluaran = '" + kd_pengeluaran + "', "
                    + "tanggal_pengeluaran = '" + tgl + "', "
                    + "jumlah_pengeluaran = '" + jml + "' "
                    + "WHERE kode_detail2 = '" + kode_detail2 + "'";
            
            Statement ubah = koneksidb.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Update data menggunakan PreparedStatement (PRT)
    public void ubahPengeluaranPRT(String kode_detail2, String kd_pengeluaran, String tgl, String jml) {
        try {
            String sqlUbah = "UPDATE pengeluaran SET kd_pengeluaran=?, tanggal_pengeluaran=?, jumlah_pengeluaran=? WHERE kode_detail2=?";
            PreparedStatement ubah = koneksidb.prepareStatement(sqlUbah);
            ubah.setString(1, kd_pengeluaran);
            ubah.setString(2, tgl);
            ubah.setString(3, jml);
            ubah.setString(4, kode_detail2);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Hapus data menggunakan Statement (STS)
    public void hapusPengeluaranSTS(String kode_detail2) {
        try {
            String sqlHapus = "DELETE FROM pengeluaran WHERE kode_detail2='" + kode_detail2 + "'";
            Statement hapus = koneksidb.createStatement();
            hapus.execute(sqlHapus);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Hapus data menggunakan PreparedStatement (PRT)
    public void hapusPengeluaranPRT(String kode_detail2) {
        try {
            String sqlHapus = "DELETE FROM pengeluaran WHERE kode_detail2=?";
            PreparedStatement hapus = koneksidb.prepareStatement(sqlHapus);
            hapus.setString(1, kode_detail2);
            hapus.execute();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
}
