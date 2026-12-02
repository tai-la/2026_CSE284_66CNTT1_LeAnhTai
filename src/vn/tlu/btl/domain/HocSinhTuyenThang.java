package vn.tlu.btl.domain;

import static vn.tlu.btl.constants.HangSo.*;

public class HocSinhTuyenThang extends HocSinh {
    private String giaiThuongQuocGia;
    private String chungChiQuocTe;
    private String loaiUuTien;

    public HocSinhTuyenThang() {
    }

    public HocSinhTuyenThang(String maHS, String hoTen, String ngaySinh, String lop,
                             String giaiThuongQuocGia, String chungChiQuocTe, String loaiUuTien) {
        super(maHS, hoTen, ngaySinh, lop);
        this.giaiThuongQuocGia = giaiThuongQuocGia;
        this.chungChiQuocTe = chungChiQuocTe;
        this.loaiUuTien = loaiUuTien;
    }

    public String getGiaiThuongQuocGia() { return giaiThuongQuocGia; }
    public void setGiaiThuongQuocGia(String giaiThuongQuocGia) { this.giaiThuongQuocGia = giaiThuongQuocGia; }

    public String getChungChiQuocTe() { return chungChiQuocTe; }
    public void setChungChiQuocTe(String chungChiQuocTe) { this.chungChiQuocTe = chungChiQuocTe; }

    public String getLoaiUuTien() { return loaiUuTien; }
    public void setLoaiUuTien(String loaiUuTien) { this.loaiUuTien = loaiUuTien; }

    @Override
    public boolean xetTuyen() {
        boolean coGiaiThuong = giaiThuongQuocGia != null && !giaiThuongQuocGia.isEmpty();
        boolean coChungChi = chungChiQuocTe != null && !chungChiQuocTe.isEmpty();
        return coGiaiThuong || coChungChi;
    }

    @Override
    public String xepLoai() {
        return xetTuyen() ? XEP_LOAI_TUYEN_THANG : XEP_LOAI_KHONG_DU_DIEU_KIEN;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Giải thưởng QG: " + giaiThuongQuocGia
                + " | Chứng chỉ QT: " + chungChiQuocTe
                + " | Loại ưu tiên: " + loaiUuTien);
    }
}
