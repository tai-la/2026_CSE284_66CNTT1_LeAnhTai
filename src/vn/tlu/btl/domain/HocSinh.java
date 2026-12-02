package vn.tlu.btl.domain;

import static vn.tlu.btl.exception.XuLyNgoaiLe.*;
import vn.tlu.btl.service.IAction;

public abstract class HocSinh implements IAction {
    private String maHS;
    private String hoTen;
    private String ngaySinh;
    private String lop;

    public HocSinh() {
    }

    public HocSinh(String maHS, String hoTen, String ngaySinh, String lop) {
        setMaHS(maHS);
        setHoTen(hoTen);
        setNgaySinh(ngaySinh);
        setLop(lop);
    }

    public String getMaHS() { return maHS; }
    public void setMaHS(String maHS) {
        kiemTraChuoi(maHS);
        this.maHS = maHS;
    }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) {
        kiemTraChuoi(hoTen);
        this.hoTen = hoTen;
    }

    public String getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(String ngaySinh) {
        kiemTraChuoi(ngaySinh);
        this.ngaySinh = ngaySinh;
    }

    public String getLop() { return lop; }
    public void setLop(String lop) {
        kiemTraChuoi(lop);
        this.lop = lop;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("Mã HS: " + maHS + " | Họ tên: " + hoTen
                + " | Ngày sinh: " + ngaySinh + " | Lớp: " + lop);
    }

}
