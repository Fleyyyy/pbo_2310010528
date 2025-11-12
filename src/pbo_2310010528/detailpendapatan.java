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
public class detailpendapatan {
    private String database = "pbo_2310010528";
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/" + database;
    public Connection koneksidb;
    public String var_kode_pendapatan, var_nama_pendapatan, var_nominal, var_tanggal, var_jenis_pendapatan = null;
    public boolean validasi = false;
    
    public detailpendapatan() {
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
            model.addColumn("Nama Pendapatan");
            model.addColumn("Nominal");
            model.addColumn("Tanggal");
            model.addColumn("Jenis Pendapatan");
            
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
    public void simpanDetailPendapatanSTS(String kode_detail, String kode_pendapatan, String nama_pendapatan, String nominal, String tanggal, String jenis_pendapatan) {
        try {
            String sql = "INSERT INTO detailpendapatan (kode_detail, kode_pendapatan, nama_pendapatan, nominal, tanggal, jenis_pendapatan) "
                    + "VALUES ('" + kode_detail + "', '" + kode_pendapatan + "', '" + nama_pendapatan + "', '" + nominal + "', '" + tanggal + "', '" + jenis_pendapatan + "')";
            String checkPrimary = "SELECT * FROM detailpendapatan WHERE kode_detail='" + kode_detail + "'";
            Statement checkdata = koneksidb.createStatement();
            ResultSet data = checkdata.executeQuery(checkPrimary);
            
            if (data.next()) {
                String isi = "\nKode Pendapatan: " + data.getString("kode_pendapatan") +
                        "\nNama Pendapatan: " + data.getString("nama_pendapatan") +
                        "\nNominal: " + data.getString("nominal") +
                        "\nTanggal: " + data.getString("tanggal") +
                        "\nJenis Pendapatan: " + data.getString("jenis_pendapatan");
                JOptionPane.showMessageDialog(null, "Kode Detail sudah terdaftar" + isi);
                
                this.validasi = true;
                this.var_kode_pendapatan = data.getString("kode_pendapatan");
                this.var_nama_pendapatan = data.getString("nama_pendapatan");
                this.var_nominal = data.getString("nominal");
                this.var_tanggal = data.getString("tanggal");
                this.var_jenis_pendapatan = data.getString("jenis_pendapatan");
            } else {
                Statement perintah = koneksidb.createStatement();
                perintah.execute(sql);
                JOptionPane.showMessageDialog(null, "Berhasil disimpan");
                
                this.validasi = false;
                this.var_kode_pendapatan = null;
                this.var_nama_pendapatan = null;
                this.var_nominal = null;
                this.var_tanggal = null;
                this.var_jenis_pendapatan = null;
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Simpan data menggunakan PreparedStatement (PST)
    public void simpanDetailPendapatanPST(String kode_detail, String kode_pendapatan, String nama_pendapatan, String nominal, String tanggal, String jenis_pendapatan) {
        try {
            String sql = "INSERT INTO detailpendapatan (kode_detail, kode_pendapatan, nama_pendapatan, nominal, tanggal, jenis_pendapatan) VALUES (?, ?, ?, ?, ?, ?)";
            String checkPrimary = "SELECT * FROM detailpendapatan WHERE kode_detail='" + kode_detail + "'";
            Statement checkdata = koneksidb.createStatement();
            ResultSet data = checkdata.executeQuery(checkPrimary);
            
            if (data.next()) {
                String isi = "\nKode Pendapatan: " + data.getString("kode_pendapatan") +
                        "\nNama Pendapatan: " + data.getString("nama_pendapatan") +
                        "\nNominal: " + data.getString("nominal") +
                        "\nTanggal: " + data.getString("tanggal") +
                        "\nJenis Pendapatan: " + data.getString("jenis_pendapatan");
                JOptionPane.showMessageDialog(null, "Kode Detail sudah terdaftar" + isi);
                
                this.validasi = true;
                this.var_kode_pendapatan = data.getString("kode_pendapatan");
                this.var_nama_pendapatan = data.getString("nama_pendapatan");
                this.var_nominal = data.getString("nominal");
                this.var_tanggal = data.getString("tanggal");
                this.var_jenis_pendapatan = data.getString("jenis_pendapatan");
            } else {
                PreparedStatement perintah = koneksidb.prepareStatement(sql);
                perintah.setString(1, kode_detail);
                perintah.setString(2, kode_pendapatan);
                perintah.setString(3, nama_pendapatan);
                perintah.setString(4, nominal);
                perintah.setString(5, tanggal);
                perintah.setString(6, jenis_pendapatan);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "Berhasil disimpan");
                
                this.validasi = false;
                this.var_kode_pendapatan = null;
                this.var_nama_pendapatan = null;
                this.var_nominal = null;
                this.var_tanggal = null;
                this.var_jenis_pendapatan = null;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Update data menggunakan Statement (STS)
    public void ubahDetailPendapatanSTS(String kode_detail, String kode_pendapatan, String nama_pendapatan, String nominal, String tanggal, String jenis_pendapatan) {
        try {
            String sqlUbah = "UPDATE detailpendapatan SET "
                    + "kode_pendapatan = '" + kode_pendapatan + "', "
                    + "nama_pendapatan = '" + nama_pendapatan + "', "
                    + "nominal = '" + nominal + "', "
                    + "tanggal = '" + tanggal + "', "
                    + "jenis_pendapatan = '" + jenis_pendapatan + "' "
                    + "WHERE kode_detail = '" + kode_detail + "'";
            
            Statement ubah = koneksidb.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Update data menggunakan PreparedStatement (PRT)
    public void ubahDetailPendapatanPRT(String kode_detail, String kode_pendapatan, String nama_pendapatan, String nominal, String tanggal, String jenis_pendapatan) {
        try {
            String sqlUbah = "UPDATE detailpendapatan SET kode_pendapatan=?, nama_pendapatan=?, nominal=?, tanggal=?, jenis_pendapatan=? WHERE kode_detail=?";
            PreparedStatement ubah = koneksidb.prepareStatement(sqlUbah);
            ubah.setString(1, kode_pendapatan);
            ubah.setString(2, nama_pendapatan);
            ubah.setString(3, nominal);
            ubah.setString(4, tanggal);
            ubah.setString(5, jenis_pendapatan);
            ubah.setString(6, kode_detail);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Hapus data menggunakan Statement (STS)
    public void hapusDetailPendapatanSTS(String kode_detail) {
        try {
            String sqlHapus = "DELETE FROM detailpendapatan WHERE kode_detail='" + kode_detail + "'";
            Statement hapus = koneksidb.createStatement();
            hapus.execute(sqlHapus);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Hapus data menggunakan PreparedStatement (PRT)
    public void hapusDetailPendapatanPRT(String kode_detail) {
        try {
            String sqlHapus = "DELETE FROM detailpendapatan WHERE kode_detail=?";
            PreparedStatement hapus = koneksidb.prepareStatement(sqlHapus);
            hapus.setString(1, kode_detail);
            hapus.execute();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
}
