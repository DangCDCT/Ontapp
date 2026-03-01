/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.HangHoa;
import Model.LoaiHang;
import Service.HangHoaService;
import Service.LoaiHangService;
import View.HangHoaView;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 *
 * @author DANG
 */
public class HangHoaController {

    private HangHoaView view;
    private HangHoaService service;
    private LoaiHangService loaiHangService;

    public HangHoaController(HangHoaView view, HangHoaService service) {
        this.view = view;
        this.service = service;
        loaiHangService = new LoaiHangService();

        init();
    }

    private void init() {
        view.hienThiDSLoaiHang(loaiHangService.selectAll());
        view.getCbMaLoai(e -> hienThiDSLoaiHang());
        view.getTblDSHH().addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                getSV();
            }
        });
        view.getBtnThem(e -> ThemSV());
        view.getBtnSua(e -> SuaSV());
        view.getBtnXoa(e -> XoaSV());
        view.hienThiDSHH(service.selectAll());
    }

    private void hienThiDSLoaiHang() {
        String tenLoai = view.getCbMaLoaiSelectedItem();
        LoaiHang loaiHang = loaiHangService.getByLoaiHang(tenLoai);

        view.hienThiDSHH(service.selectAllSVbyClass(loaiHang.getMaLoai()));
    }

    private void getSV() {
        int t = view.getTblDSHH().getSelectedRow();
        if (t < 0) {
            return;
        }
        view.setTxtMaHang(view.getTblDSHH().getValueAt(t, 0).toString());
        view.setTxtTenHang(view.getTblDSHH().getValueAt(t, 1).toString());
        view.setCbMaLoai(view.getTblDSHH().getValueAt(t, 2).toString());
        view.setTxtSoLuongTon(Integer.parseInt(view.getTblDSHH().getValueAt(t, 3).toString()));
        view.setTxtGia(Double.parseDouble(view.getTblDSHH().getValueAt(t, 4).toString()));
        String Tenloai = view.getTblDSHH().getValueAt(t, 3).toString();
        view.getCbMaLoai().setSelectedItem(Tenloai);
    }

    private void ThemSV() {
        String maHang = view.getTxtMaHang();
        String tenHang = view.getTxtTenHang();
        String maLoai = view.getCbMaLoaiSelectedItem();
        int soLuongTon = view.getTxtSoLuongTon();
        double gia = view.getTxtGia();

        if (maHang.isEmpty() || tenHang.isEmpty()) {
            view.thongBao("mã và tên hàng không được để trống");
            return;
        }

//        LoaiHang loaiHang = loaiHangService.getByTenLoaiHang(loaiHang);
//        if (loaiHang == null) {
//            view.thongBao("Lớp không tồn tại");
//            return;
//        }

        HangHoa hh = new HangHoa(maHang, tenHang, maLoai, soLuongTon, gia);

        if (view.thongBaoXacNhan("Bạn có muốn thêm Hàng hóa mới không ?")) {
            service.themSinhVien(hh);
            view.hienThiDSHH(service.selectAll());
            view.clearForm();
        }

    }

    private void SuaSV() {
        int t = view.getTblDSHH().getSelectedRow();
        if (t < 0) {
            view.thongBao("Vui lòng chọn hàng hóa cần sửa");
            return;
        }

        String maHang = view.getTxtMaHang();
        String tenHang = view.getTxtTenHang();
        String maLoai = view.getCbMaLoaiSelectedItem();
        int soLuongTon = view.getTxtSoLuongTon();
        double gia = view.getTxtGia();

        if (maHang.isEmpty() || tenHang.isEmpty()) {
            view.thongBao("MSSV và họ tên không được để trống");
            return;
        }

//        LoaiHang loaiHang = loaiHangService.getByTenLop(LoaiHang);
//        if (loaiHang == null) {
//            view.thongBao("Lớp không tồn tại");
//            return;
//        }

        HangHoa hh = new HangHoa(maHang, tenHang, maLoai, soLuongTon, gia);
        if (view.thongBaoXacNhan("Bạn có muốn sửa hàng hóa không ?")) {
            service.capnhatSinhVien(hh);
            view.hienThiDSHH(service.selectAll());
            view.clearForm();
        }
        
    }
    
    private void XoaSV(){
        int t = view.getTblDSHH().getSelectedRow();
        if (t == -1) {
            view.thongBao("Vui lòng chọn hàng hóa cần xóa");
            return;
        }
        
        String maSV = view.getTblDSHH().getValueAt(t, 0).toString();
        
        if (view.thongBaoXacNhan("Bạn có chắc muốn xóa hàng hóa này không?")) {
            service.xoaSinhVien(maSV);
            view.hienThiDSHH(service.selectAll());
            view.clearForm();
        }
        
    }
}

