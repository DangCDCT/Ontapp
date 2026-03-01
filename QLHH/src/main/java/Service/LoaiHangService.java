/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Model.LoaiHang;
import Repository.LoaiHangRepository;
import java.util.List;

/**
 *
 * @author DANG
 */
public class LoaiHangService {
    private LoaiHangRepository repo;
    
    public LoaiHangService( ) {
        this.repo = new LoaiHangRepository();
    }
    
    public List<LoaiHang> selectAll() {
        return repo.selectAll();
    }
    
    public LoaiHang getByLoaiHang(String tenLoai) {
        return repo.getByTenLop(tenLoai);
    }
    
    public int themLoaiHang(LoaiHang loaiHang) {
        return repo.themLoaiHang(loaiHang);
    }
    
    public int xoaLoaiHang(String maLoai) {
        return repo.xoaLoaiHang(maLoai);
    }

    public int capnhatLoaiHang(LoaiHang loaiHang) {
        return repo.capnhatLoaiHang(loaiHang);
    }
}
