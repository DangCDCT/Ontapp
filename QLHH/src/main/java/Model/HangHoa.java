/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author DANG
 */
public class HangHoa {
    private String maHang;
    private String tenHang;
    private String maLoai;
    private int soLuongTon;
    private double gia;

    public HangHoa() {
    }

    public HangHoa(String maHang, String tenHang, String maLoai, int soLuongTon, double gia) {
        this.maHang = maHang;
        this.tenHang = tenHang;
        this.maLoai = maLoai;
        this.soLuongTon = soLuongTon;
        this.gia = gia;
    }

    public String getMaHang() {
        return maHang;
    }

    public void setMaHang(String maHang) {
        this.maHang = maHang;
    }

    public String getTenHang() {
        return tenHang;
    }

    public void setTenHang(String tenHang) {
        this.tenHang = tenHang;
    }

    public String getMaLoai() {
        return maLoai;
    }

    public void setMaLoai(String maLoai) {
        this.maLoai = maLoai;
    }

    public int getSoLuongTon() {
        return soLuongTon;
    }

    public void setSoLuongTon(int soLuongTon) {
        this.soLuongTon = soLuongTon;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    @Override
    public String toString() {
        return "HangHoa{" + "maHang=" + maHang + ", tenHang=" + tenHang + ", maLoai=" + maLoai + ", soLuongTon=" + soLuongTon + ", gia=" + gia + '}';
    }
    
}
