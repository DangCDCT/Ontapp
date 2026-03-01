/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.qlhh;

import Controller.HangHoaController;
import Controller.LoaiHangController;
import Service.HangHoaService;
import Service.LoaiHangService;
import View.HangHoaView;
import View.LoaiHangView;
import javax.swing.SwingUtilities;

/**
 *
 * @author DANG
 */
public class QLHH {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {         
//            LoaiHangView view = new LoaiHangView();
//            LoaiHangService service = new LoaiHangService();
//            LoaiHangController controller = new LoaiHangController(view, service);     
            HangHoaView view = new HangHoaView();
            HangHoaService service = new HangHoaService();
            HangHoaController controller = new HangHoaController(view, service);     
            view.setVisible(true);
            view.setLocationRelativeTo(null);
        });
    }
}
