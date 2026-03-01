/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Model.HangHoa;
import Repository.HangHoaRepository;
import java.util.List;

/**
 *
 * @author DANG
 */
public class HangHoaService {
    private HangHoaRepository repo;

    public HangHoaService() {
        this.repo = new HangHoaRepository();
    }
    
    public List<HangHoa> selectAll() {
        return repo.selectAll();
    }
     
    public List<HangHoa> selectAllSVbyClass(String maLoai){
        return repo.selectAllSVbyClass(maLoai);
    }
    
    public HangHoa getByTenLoaiHang(String loaihang){
        return repo.getByTenHang(loaihang);
    }
    
    public int themSinhVien(HangHoa hangHoa){
        return repo.themHangHoa(hangHoa);
    }
    
    public int xoaSinhVien(String maHang){
        return repo.xoaHangHoa(maHang);
    }
    
    public int capnhatSinhVien(HangHoa hangHoa){
        return repo.capnhatHangHoa(hangHoa);
    }
}
