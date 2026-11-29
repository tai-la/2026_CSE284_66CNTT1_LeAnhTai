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
        this.soBaoDanh = soBaoDanh;
        this.diemToan = diemToan;
        this.diemVan = diemVan;
        this.diemAnh = diemAnh;
        this.diemUuTien = diemUuTien;
    }

    public String getSoBaoDanh() { return soBaoDanh; }
    public void setSoBaoDanh(String soBaoDanh) { this.soBaoDanh = soBaoDanh; }

    public double getDiemToan() { return diemToan; }
    public void setDiemToan(double diemToan) { this.diemToan = diemToan; }

    public double getDiemVan() { return diemVan; }
    public void setDiemVan(double diemVan) { this.diemVan = diemVan; }

    public double getDiemAnh() { return diemAnh; }
    public void setDiemAnh(double diemAnh) { this.diemAnh = diemAnh; }

    public double getDiemUuTien() { return diemUuTien; }
    public void setDiemUuTien(double diemUuTien) { this.diemUuTien = diemUuTien; }

    public double tinhTongDiem() {
        return diemToan + diemVan + diemAnh + diemUuTien;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("SBD: " + soBaoDanh + " | Toán: " + diemToan + " | Văn: " + diemVan
                + " | Anh: " + diemAnh + " | Ưu tiên: " + diemUuTien);
    }
}
