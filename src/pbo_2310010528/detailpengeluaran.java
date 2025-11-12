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
public class detailpengeluaran {
    private String database = "pbo_2310010528";
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/" + database;
    public Connection koneksidb;
    public String var_kode_pengeluaran, var_nama_pengeluaran, var_nominal, var_tanggal, var_jenis_pengeluaran = null;
    public boolean validasi = false;
    
    public detailpengeluaran() {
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
            model.addColumn("Nama Pengeluaran");
            model.addColumn("Nominal");
            model.addColumn("Tanggal");
            model.addColumn("Jenis Pengeluaran");
            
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
    public void simpanDetailPengeluaranSTS(String kode_detail2, String kode_pengeluaran, String nama_pengeluaran, String nominal, String tanggal, String jenis_pengeluaran) {
        try {
            String sql = "INSERT INTO detailpengeluaran (kode_detail2, kode_pengeluaran, nama_pengeluaran, nominal, tanggal, jenis_pengeluaran) "
                    + "VALUES ('" + kode_detail2 + "', '" + kode_pengeluaran + "', '" + nama_pengeluaran + "', '" + nominal + "', '" + tanggal + "', '" + jenis_pengeluaran + "')";
            String checkPrimary = "SELECT * FROM detailpengeluaran WHERE kode_detail2='" + kode_detail2 + "'";
            Statement checkdata = koneksidb.createStatement();
            ResultSet data = checkdata.executeQuery(checkPrimary);
            
            if (data.next()) {
                String isi = "\nKode Pengeluaran: " + data.getString("kode_pengeluaran") +
                        "\nNama Pengeluaran: " + data.getString("nama_pengeluaran") +
                        "\nNominal: " + data.getString("nominal") +
                        "\nTanggal: " + data.getString("tanggal") +
                        "\nJenis Pengeluaran: " + data.getString("jenis_pengeluaran");
                JOptionPane.showMessageDialog(null, "Kode Detail 2 sudah terdaftar" + isi);
                
                this.validasi = true;
                this.var_kode_pengeluaran = data.getString("kode_pengeluaran");
                this.var_nama_pengeluaran = data.getString("nama_pengeluaran");
                this.var_nominal = data.getString("nominal");
                this.var_tanggal = data.getString("tanggal");
                this.var_jenis_pengeluaran = data.getString("jenis_pengeluaran");
            } else {
                Statement perintah = koneksidb.createStatement();
                perintah.execute(sql);
                JOptionPane.showMessageDialog(null, "Berhasil disimpan");
                
                this.validasi = false;
                this.var_kode_pengeluaran = null;
                this.var_nama_pengeluaran = null;
                this.var_nominal = null;
                this.var_tanggal = null;
                this.var_jenis_pengeluaran = null;
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Simpan data menggunakan PreparedStatement (PST)
    public void simpanDetailPengeluaranPST(String kode_detail2, String kode_pengeluaran, String nama_pengeluaran, String nominal, String tanggal, String jenis_pengeluaran) {
        try {
            String sql = "INSERT INTO detailpengeluaran (kode_detail2, kode_pengeluaran, nama_pengeluaran, nominal, tanggal, jenis_pengeluaran) VALUES (?, ?, ?, ?, ?, ?)";
            String checkPrimary = "SELECT * FROM detailpengeluaran WHERE kode_detail2='" + kode_detail2 + "'";
            Statement checkdata = koneksidb.createStatement();
            ResultSet data = checkdata.executeQuery(checkPrimary);
            
            if (data.next()) {
                String isi = "\nKode Pengeluaran: " + data.getString("kode_pengeluaran") +
                        "\nNama Pengeluaran: " + data.getString("nama_pengeluaran") +
                        "\nNominal: " + data.getString("nominal") +
                        "\nTanggal: " + data.getString("tanggal") +
                        "\nJenis Pengeluaran: " + data.getString("jenis_pengeluaran");
                JOptionPane.showMessageDialog(null, "Kode Detail 2 sudah terdaftar" + isi);
                
                this.validasi = true;
                this.var_kode_pengeluaran = data.getString("kode_pengeluaran");
                this.var_nama_pengeluaran = data.getString("nama_pengeluaran");
                this.var_nominal = data.getString("nominal");
                this.var_tanggal = data.getString("tanggal");
                this.var_jenis_pengeluaran = data.getString("jenis_pengeluaran");
            } else {
                PreparedStatement perintah = koneksidb.prepareStatement(sql);
                perintah.setString(1, kode_detail2);
                perintah.setString(2, kode_pengeluaran);
                perintah.setString(3, nama_pengeluaran);
                perintah.setString(4, nominal);
                perintah.setString(5, tanggal);
                perintah.setString(6, jenis_pengeluaran);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "Berhasil disimpan");
                
                this.validasi = false;
                this.var_kode_pengeluaran = null;
                this.var_nama_pengeluaran = null;
                this.var_nominal = null;
                this.var_tanggal = null;
                this.var_jenis_pengeluaran = null;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Update data menggunakan Statement (STS)
    public void ubahDetailPengeluaranSTS(String kode_detail2, String kode_pengeluaran, String nama_pengeluaran, String nominal, String tanggal, String jenis_pengeluaran) {
        try {
            String sqlUbah = "UPDATE detailpengeluaran SET "
                    + "kode_pengeluaran = '" + kode_pengeluaran + "', "
                    + "nama_pengeluaran = '" + nama_pengeluaran + "', "
                    + "nominal = '" + nominal + "', "
                    + "tanggal = '" + tanggal + "', "
                    + "jenis_pengeluaran = '" + jenis_pengeluaran + "' "
                    + "WHERE kode_detail2 = '" + kode_detail2 + "'";
            
            Statement ubah = koneksidb.createStatement();
            ubah.execute(sqlUbah);
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Update data menggunakan PreparedStatement (PRT)
    public void ubahDetailPengeluaranPRT(String kode_detail2, String kode_pengeluaran, String nama_pengeluaran, String nominal, String tanggal, String jenis_pengeluaran) {
        try {
            String sqlUbah = "UPDATE detailpengeluaran SET kode_pengeluaran=?, nama_pengeluaran=?, nominal=?, tanggal=?, jenis_pengeluaran=? WHERE kode_detail2=?";
            PreparedStatement ubah = koneksidb.prepareStatement(sqlUbah);
            ubah.setString(1, kode_pengeluaran);
            ubah.setString(2, nama_pengeluaran);
            ubah.setString(3, nominal);
            ubah.setString(4, tanggal);
            ubah.setString(5, jenis_pengeluaran);
            ubah.setString(6, kode_detail2);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Hapus data menggunakan Statement (STS)
    public void hapusDetailPengeluaranSTS(String kode_detail2) {
        try {
            String sqlHapus = "DELETE FROM detailpengeluaran WHERE kode_detail2='" + kode_detail2 + "'";
            Statement hapus = koneksidb.createStatement();
            hapus.execute(sqlHapus);
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    // Hapus data menggunakan PreparedStatement (PRT)
    public void hapusDetailPengeluaranPRT(String kode_detail2) {
        try {
            String sqlHapus = "DELETE FROM detailpengeluaran WHERE kode_detail2=?";
            PreparedStatement hapus = koneksidb.prepareStatement(sqlHapus);
            hapus.setString(1, kode_detail2);
            hapus.execute();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

}
