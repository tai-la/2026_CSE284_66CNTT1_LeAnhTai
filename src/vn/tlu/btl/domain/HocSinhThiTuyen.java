package vn.tlu.btl.domain;

import static vn.tlu.btl.constants.HangSo.*;
import static vn.tlu.btl.exception.XuLyNgoaiLe.*;

public class HocSinhThiTuyen extends HocSinh {
    private String soBaoDanh;
    private double diemToan;
    private double diemVan;
    private double diemAnh;
    private double diemUuTien;

    public HocSinhThiTuyen() {
    }

    public HocSinhThiTuyen(String maHS, String hoTen, String ngaySinh, String lop,
                           String soBaoDanh, double diemToan, double diemVan,
                           double diemAnh, double diemUuTien) {
        super(maHS, hoTen, ngaySinh, lop);
        setSoBaoDanh(soBaoDanh);
        setDiemToan(diemToan);
        setDiemVan(diemVan);
        setDiemAnh(diemAnh);
        setDiemUuTien(diemUuTien);
    }

    public String getSoBaoDanh() { return soBaoDanh; }
    public void setSoBaoDanh(String soBaoDanh) {
        kiemTraChuoi(soBaoDanh);
        this.soBaoDanh = soBaoDanh;
    }

    public double getDiemToan() { return diemToan; }
    public void setDiemToan(double diemToan) {
        kiemTraDiem(diemToan, 10);
        this.diemToan = diemToan;
    }

    public double getDiemVan() { return diemVan; }
    public void setDiemVan(double diemVan) {
        kiemTraDiem(diemVan, 10);
        this.diemVan = diemVan;
    }

    public double getDiemAnh() { return diemAnh; }
    public void setDiemAnh(double diemAnh) {
        kiemTraDiem(diemAnh, 10);
        this.diemAnh = diemAnh;
    }

    public double getDiemUuTien() { return diemUuTien; }
    public void setDiemUuTien(double diemUuTien) {
        kiemTraDiem(diemUuTien, 3);
        this.diemUuTien = diemUuTien;
    }

    public double tinhTongDiem() {
        return diemToan + diemVan + diemAnh + diemUuTien;
    }

    @Override
    public String xepLoai() {
        double tong = tinhTongDiem();
        if (tong >= DIEM_XUAT_SAC) return XEP_LOAI_XUAT_SAC;
        if (tong >= DIEM_GIOI) return XEP_LOAI_GIOI;
        if (tong >= DIEM_CHUAN) return XEP_LOAI_KHA;
        return XEP_LOAI_CHUA_DAT;
    }

    @Override
    public boolean xetTuyen() {
        return tinhTongDiem() >= DIEM_CHUAN;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("SBD: " + soBaoDanh + " | Toán: " + diemToan + " | Văn: " + diemVan
                + " | Anh: " + diemAnh + " | Ưu tiên: " + diemUuTien);
    }
}
