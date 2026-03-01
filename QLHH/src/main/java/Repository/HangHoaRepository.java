/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository;

import Data.DataConnection;
import Model.HangHoa;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author DANG
 */
public class HangHoaRepository {
    public List<HangHoa> selectAll() {
        List<HangHoa> listHangHoa = new ArrayList<>();
        try {
            Statement stm = DataConnection.getConnection()
                    .createStatement();
            String sql = "select * from HangHoa";
            ResultSet rs = stm.executeQuery(sql);
            while (rs.next()) {
                
                String maHang = rs.getString("maHang");
                String tenHang = rs.getString("tenHang");
                String maLoai = rs.getString("maLoai");
                int soLuongTon = rs.getInt("soLuongTon");
                double gia = rs.getDouble("gia");
                HangHoa hangHoa = new HangHoa(maHang, tenHang, maLoai, soLuongTon, gia);
                listHangHoa.add(hangHoa);
            }
            rs.close();

        } catch (Exception e) {
        }
        return listHangHoa;
    }
    
    public List<HangHoa> selectAllSVbyClass(String maLoai) {
        List<HangHoa> listHangHoa = new ArrayList<>();
        try {  
            String sql = "select * from HangHoa where maloai like ?";
            PreparedStatement ps = DataConnection.getConnection().prepareStatement(sql);
            ps.setString(1, maLoai);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {              
                
                String maHang = rs.getString("maHang");
                String tenHang = rs.getString("tenHang");
                String mL = rs.getString("maLoai");
                int soLuongTon = rs.getInt("soLuongTon");
                double gia = rs.getDouble("gia");
                HangHoa hangHoa = new HangHoa(maHang, tenHang, mL, soLuongTon, gia);
                listHangHoa.add(hangHoa);
            }
            rs.close();

        } catch (Exception e) {
        }
        return listHangHoa;
    }

    public HangHoa getByTenHang(String tenHang) {
        HangHoa hangHoa = new HangHoa();
        try {
            String sql = "Select * from HangHoa where TenHang like ?";
            PreparedStatement ps = DataConnection.getConnection().prepareStatement(sql);
            ps.setString(1, "%" + tenHang.trim() + "%");

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String maHang = rs.getString("maHang");
                String tH = rs.getString("tenHang");
                String maLoai = rs.getString("maLoai");
                int soLuongTon = rs.getInt("soLuongTon");
                double gia = rs.getDouble("gia");
                hangHoa = new HangHoa(maHang, tH, maLoai, soLuongTon, gia);
            }
            rs.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return hangHoa;
    }

    public int themHangHoa(HangHoa hangHoa) {
        int kq = 0;
        try {
            String sql = "INSERT INTO HangHoa (mahang,tenHang,maloai,soLuongTon,gia) VALUES (?,?,?,?,?)";
            PreparedStatement pr = DataConnection.getConnection().prepareStatement(sql);
            pr.setString(1, hangHoa.getMaHang());
            pr.setString(2, hangHoa.getTenHang());
            pr.setString(3, hangHoa.getMaLoai());
            pr.setInt(4, hangHoa.getSoLuongTon());
            pr.setDouble(5, hangHoa.getGia());
            kq = pr.executeUpdate();
            pr.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kq;
    }

    public int xoaHangHoa(String maHangHoa) {
        int kq = 0;
        try {
            String sql = "delete from HangHoa where maHang =?";
            try (PreparedStatement pr = DataConnection.getConnection().prepareStatement(sql)) {
                pr.setString(1, maHangHoa);
                kq = pr.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kq;
    }

    public int capnhatHangHoa(HangHoa hangHoa) {
        int kq = 0;
        try {
            String sql = "UPDATE HangHoa SET tenHang=?, maLoai=?, soLuongTon=?, gia=? WHERE maHang=?";
            try (PreparedStatement pr = DataConnection.getConnection().prepareStatement(sql)) {
                
            pr.setString(1, hangHoa.getTenHang());
            pr.setString(2, hangHoa.getMaLoai());
            pr.setInt(3, hangHoa.getSoLuongTon());
            pr.setDouble(4, hangHoa.getGia());
            pr.setString(5, hangHoa.getMaHang());
                kq = pr.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kq;

    }
}

