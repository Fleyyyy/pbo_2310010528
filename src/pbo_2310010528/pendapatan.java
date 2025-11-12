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
public class pendapatan {
    private String database = "pbo_2310010528";
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/" + database;
    public Connection koneksidb;
    public String var_kd_pendapatan, var_tanggal, var_jumlah = null;
    public boolean validasi = false;
    
    public pendapatan() {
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
            
            model.addColumn("Kode Detail");
            model.addColumn("Kode Pendapatan");
            model.addColumn("Tanggal Pendapatan");
            model.addColumn("Jumlah Pendapatan");
            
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
    public void simpanPendapatanSTS(String kode_detail, String kd_pendapatan, String tgl, String jml) {
        try {
            String sql = "INSERT INTO pendapatan (kode_detail, kd_pendapatan, tanggal_pendapatan, jumlah_pendapatan) "
                    + "VALUES ('" + kode_detail + "', '" + kd_pendapatan + "', '" + tgl + "', '" + jml + "')";
            String checkPrimary = "SELECT * FROM pendapatan WHERE kode_detail='" + kode_detail + "'";
            Statement checkdata = koneksidb.createStatement();
            ResultSet data = checkdata.executeQuery(checkPrimary);
            
            if (data.next()) {
                String isi = "\nKode Pendapatan: " + data.getString("kd_pendapatan") +
                        "\nTanggal: " + data.getString("tanggal_pendapatan") +
                        "\nJumlah: " + data.getString("jumlah_pendapatan");
                JOptionPane.showMessageDialog(null, "Kode Detail sudah terdaftar" + isi);
                
                this.validasi = true;
                this.var_kd_pendapatan = data.getString("kd_pendapatan");
                this.var_tanggal = data.getString("tanggal_pendapatan");
                this.var_jumlah = data.getString("jumlah_pendapatan");
            } else {
                Statement perintah = koneksidb.createStatement();
                perintah.execute(sql);
                JOptionPane.showMessageDialog(null, "Berhasil disimpan");
                
                this.validasi = false;
                this.var_kd_pendapatan = null;
                this.var_tanggal = null;
                this.var_jumlah = null;
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Simpan data menggunakan PreparedStatement (PST)
    public void simpanPendapatanPST(String kode_detail, String kd_pendapatan, String tgl, String jml) {
        try {
            String sql = "INSERT INTO pendapatan (kode_detail, kd_pendapatan, tanggal_pendapatan, jumlah_pendapatan) VALUES (?, ?, ?, ?)";
            String checkPrimary = "SELECT * FROM pendapatan WHERE kode_detail='" + kode_detail + "'";
            Statement checkdata = koneksidb.createStatement();
            ResultSet data = checkdata.executeQuery(checkPrimary);
            
            if (data.next()) {
                String isi = "\nKode Pendapatan: " + data.getString("kd_pendapatan") +
                        "\nTanggal: " + data.getString("tanggal_pendapatan") +
                        "\nJumlah: " + data.getString("jumlah_pendapatan");
                JOptionPane.showMessageDialog(null, "Kode Detail sudah terdaftar" + isi);
                
                this.validasi = true;
                this.var_kd_pendapatan = data.getString("kd_pendapatan");
                this.var_tanggal = data.getString("tanggal_pendapatan");
                this.var_jumlah = data.getString("jumlah_pendapatan");
            } else {
                PreparedStatement perintah = koneksidb.prepareStatement(sql);
                perintah.setString(1, kode_detail);
                perintah.setString(2, kd_pendapatan);
                perintah.setString(3, tgl);
                perintah.setString(4, jml);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "Berhasil disimpan");
                
                this.validasi = false;
                this.var_kd_pendapatan = null;
                this.var_tanggal = null;
                this.var_jumlah = null;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Update data menggunakan Statement (STS)
    public void ubahPendapatanSTS(String kode_detail, String kd_pendapatan, String tgl, String jml) {
        try {
            String sqlUbah = "UPDATE pendapatan SET "
                    + "kd_pendapatan = '" + kd_pendapatan + "', "
                    + "tanggal_pendapatan = '" + tgl + "', "
                    + "jumlah_pendapatan = '" + jml + "' "
                    + "WHERE kode_detail = '" + kode_detail + "'";
            
            Statement ubah = koneksidb.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Update data menggunakan PreparedStatement (PRT)
    public void ubahPendapatanPRT(String kode_detail, String kd_pendapatan, String tgl, String jml) {
        try {
            String sqlUbah = "UPDATE pendapatan SET kd_pendapatan=?, tanggal_pendapatan=?, jumlah_pendapatan=? WHERE kode_detail=?";
            PreparedStatement ubah = koneksidb.prepareStatement(sqlUbah);
            ubah.setString(1, kd_pendapatan);
            ubah.setString(2, tgl);
            ubah.setString(3, jml);
            ubah.setString(4, kode_detail);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Hapus data menggunakan Statement (STS)
    public void hapusPendapatanSTS(String kode_detail) {
        try {
            String sqlHapus = "DELETE FROM pendapatan WHERE kode_detail='" + kode_detail + "'";
            Statement hapus = koneksidb.createStatement();
            hapus.execute(sqlHapus);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Hapus data menggunakan PreparedStatement (PRT)
    public void hapusPendapatanPRT(String kode_detail) {
        try {
            String sqlHapus = "DELETE FROM pendapatan WHERE kode_detail=?";
            PreparedStatement hapus = koneksidb.prepareStatement(sqlHapus);
            hapus.setString(1, kode_detail);
            hapus.execute();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
}
