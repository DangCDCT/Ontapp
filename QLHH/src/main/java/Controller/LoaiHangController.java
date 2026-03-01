/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.LoaiHang;
import Service.LoaiHangService;
import View.LoaiHangView;

/**
 *
 * @author DANG
 */
public class LoaiHangController {
    private LoaiHangView view;
    private LoaiHangService Service;

    public LoaiHangController(LoaiHangView view, LoaiHangService service) {
        this.view = view;
        this.Service = service;

        init();
    }

    private void init() {
        view.hienThiDSLH(Service.selectAll());
        view.getBtnThem(e -> themLoaiHang());
        view.getBtnSua(e -> suaLoaiHang());
        view.getBtnXoa(e -> xoaLoaiHang());

        view.addTableClickListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                hienThiThongTinTuBang();
            }
        });
    }

    private void hienThiThongTinTuBang() {
        int row = view.getSelectedRow();
        if (row >= 0) {
            String maLoai = view.getValueAt(row, 0);
            String tenLoai = view.getValueAt(row, 1);
            view.setTxtMaLoai(maLoai);
            view.setTxtTenLoai(tenLoai);
        }
    }

    private void themLoaiHang() {
        String maLoai = view.getTxtMaLoai();
        String tenLoai = view.getTxtTenLoai();
        LoaiHang loaiHang = new LoaiHang(maLoai, tenLoai);

        if (view.getTxtMaLoai().isEmpty()) {
            view.thongbao("Bạn chưa nhập mã loại");
            view.maLoaiRequesFOcus();
            return;
        }
        if (view.getTxtTenLoai().isEmpty()) {
            view.thongbao("Bạn chưa nhập tên loại");
            view.tenLoaiRequesFOcus();
            return;
        }

        if (view.xacNhan("Bạn có muốn thêm loại hàng này không?", "thông báo")) {
            Service.themLoaiHang(loaiHang);
            view.hienThiDSLH(Service.selectAll());
        }
        view.xoaDL();
    }

    private void suaLoaiHang() {
        String maLoai = view.getTxtMaLoai();
        String tenLoai = view.getTxtTenLoai();
        LoaiHang loaiHang = new LoaiHang(maLoai, tenLoai);

        if (view.getTxtMaLoai().isEmpty()) {
            view.thongbao("Vui lòng nhập mã loại cần sửa!");
            view.maLoaiRequesFOcus();
            return;
        }
        
        if (view.getTxtTenLoai().isEmpty()) {
            view.thongbao("Vui lòng nhập tên loại mới!");
            view.tenLoaiRequesFOcus();
            return;
        }

        if (view.xacNhan("Bạn có muốn cập nhật loại hàng này không?", "Thông báo")) {
            int kq = Service.capnhatLoaiHang(loaiHang);
            if (kq > 0) {
                view.thongbao("Cập nhật thành công!");
                view.hienThiDSLH(Service.selectAll());
            } else {
                view.thongbao("Bạn không thể cập nhật mã loại!");
            }
        }
        view.xoaDL();
    }

    private void xoaLoaiHang() {
        String maLoai = view.getTxtMaLoai();
        if (view.getTxtTenLoai().isEmpty()) {
            view.thongbao("Vui lòng chọn loại hàng cần xóa");
            return;
        }

        if (view.xacNhan("Bạn có muốn xóa loại hàng không?", "thông báo")) {
            Service.xoaLoaiHang(maLoai);
            view.hienThiDSLH(Service.selectAll());
            view.thongbao("Xóa thành công!");
        }
        view.xoaDL();
    }
}
