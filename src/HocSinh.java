public class HocSinh {
    private String maHS;
    private String hoTen;
    private String ngaySinh;
    private String lop;

    public HocSinh() {
    }

    public HocSinh(String maHS, String hoTen, String ngaySinh, String lop) {
        this.maHS = maHS;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.lop = lop;
    }

    public String getMaHS() { return maHS; }
    public void setMaHS(String maHS) { this.maHS = maHS; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(String ngaySinh) { this.ngaySinh = ngaySinh; }

    public String getLop() { return lop; }
    public void setLop(String lop) { this.lop = lop; }

    public void hienThiThongTin() {
        System.out.println("Mã HS: " + maHS + " | Họ tên: " + hoTen
                + " | Ngày sinh: " + ngaySinh + " | Lớp: " + lop);
    }
}
