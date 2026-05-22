package com.nct.quanlynuochoa.model;

@SuppressWarnings("unused")
public class NuocHoa {
    private int id;
    private String ma;
    private String ten;
    private String thuongHieu;
    private double gia;
    private int dungTich;
    private String gioiTinh;
    private String moTa;

    public NuocHoa() {
    }

    public NuocHoa(String ma, String ten, String thuongHieu, double gia, int dungTich, String gioiTinh, String moTa) {
        this.ma = ma;
        this.ten = ten;
        this.thuongHieu = thuongHieu;
        this.gia = gia;
        this.dungTich = dungTich;
        this.gioiTinh = gioiTinh;
        this.moTa = moTa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getThuongHieu() {
        return thuongHieu;
    }

    public void setThuongHieu(String thuongHieu) {
        this.thuongHieu = thuongHieu;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public int getDungTich() {
        return dungTich;
    }

    public void setDungTich(int dungTich) {
        this.dungTich = dungTich;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public String getTenNH() {
        return ten;
    }
}

