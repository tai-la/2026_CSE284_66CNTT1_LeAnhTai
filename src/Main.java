public class Main {
    public static void main(String[] args) {
        HocSinhTuyenThang tt = new HocSinhTuyenThang("TT01", "Nguyễn Văn An", "15/03/2010", "6A1",
                "Giải Nhì HSG Quốc gia", "IELTS 7.5", "Ưu tiên 1");
        tt.hienThiThongTin();
        System.out.println("Xét tuyển hợp lệ: " + tt.xetTuyen());
        System.out.println();

        HocSinhThiTuyen ts = new HocSinhThiTuyen("TS01", "Lê Văn Cường", "20/11/2010", "6A3",
                "SBD001", 8.0, 7.5, 9.0, 1.0);
        ts.hienThiThongTin();
        System.out.println("Tổng điểm: " + ts.tinhTongDiem());
    }
}
