/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository;

import Data.DataConnection;
import Model.LoaiHang;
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
public class LoaiHangRepository {
    public List<LoaiHang> selectAll() {
        List<LoaiHang> listLop = new ArrayList<>();
        try {
            Statement stm = DataConnection.getConnection()
                    .createStatement();
            String sql = "select * from LoaiHang";
            ResultSet rs = stm.executeQuery(sql);
            while (rs.next()) {
                String maLoai = rs.getString("maloai");
                String tenLoai = rs.getString("tenloai");
                LoaiHang loaiHang = new LoaiHang(maLoai, tenLoai);
                listLop.add(loaiHang);
            }
            rs.close();

        } catch (Exception e) {
        }
        return listLop;
    }

    public LoaiHang getByTenLop(String tenLoai) {
        LoaiHang loaiHang = new LoaiHang();
        try {
            String sql = "Select * from LoaiHang where TenLoai like ?";
            PreparedStatement ps = DataConnection.getConnection().prepareStatement(sql);
            ps.setString(1, "%" + tenLoai.trim() + "%");

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String maLoai = rs.getString("MaLoai");
                loaiHang = new LoaiHang(maLoai, rs.getString("TenLoai"));
            }
            rs.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return loaiHang;
    }

    public int themLoaiHang(LoaiHang loaiHang) {
        int kq = 0;
        try {
            String sql = "INSERT INTO LoaiHang (maLoai, tenLoai) VALUES (?,?)";
            PreparedStatement pr = DataConnection.getConnection().prepareStatement(sql);
            pr.setString(1, loaiHang.getMaLoai());
            pr.setString(2, loaiHang.getTenLoai());
            kq = pr.executeUpdate();
            pr.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kq;
    }

    public int xoaLoaiHang(String maLoai) {
        int kq = 0;
        try {
            String sql = "delete from LoaiHang where MaLoai =?";
            try (PreparedStatement pr = DataConnection.getConnection().prepareStatement(sql)) {
                pr.setString(1, maLoai);
                kq = pr.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kq;
    }

    public int capnhatLoaiHang(LoaiHang loaiHang) {
        int kq = 0;
        try {
            String sql = "update LoaiHang set TenLoai=? where MaLoai =?";
            try (PreparedStatement pr = DataConnection.getConnection().prepareStatement(sql)) {
                pr.setString(1, loaiHang.getTenLoai());
                pr.setString(2, loaiHang.getMaLoai());
                kq = pr.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kq;
    }
}
