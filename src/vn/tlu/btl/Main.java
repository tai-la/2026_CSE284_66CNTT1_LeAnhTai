package vn.tlu.btl;

import java.util.ArrayList;
import java.util.List;
import vn.tlu.btl.domain.HocSinh;
import vn.tlu.btl.domain.HocSinhThiTuyen;
import vn.tlu.btl.domain.HocSinhTuyenThang;
import vn.tlu.btl.exception.XuLyNgoaiLe;

public class Main {
    public static void main(String[] args) {
        List<HocSinh> ds = new ArrayList<>();

        try {
            ds.add(new HocSinhTuyenThang("TT01", "Nguyễn Văn An", "15/03/2010", "6A1",
                    "Giải Nhì HSG Quốc gia", "IELTS 7.5", "Ưu tiên 1"));
            ds.add(new HocSinhThiTuyen("TS01", "Lê Văn Cường", "20/11/2010", "6A3",
                    "SBD001", 8.0, 7.5, 9.0, 1.0));
        } catch (Exception e) {
            XuLyNgoaiLe.xuLyNgoaiLe(e);
        }

        try {
            ds.add(new HocSinhThiTuyen("TS02", "Trần Thị Bình", "05/05/2010", "6A2",
                    "SBD002", 11.0, 7.0, 8.0, 0.0));
        } catch (Exception e) {
            XuLyNgoaiLe.xuLyNgoaiLe(e);
        }

        for (HocSinh hs : ds) {
            hs.hienThiThongTin();
            System.out.println("Xét tuyển hợp lệ: " + hs.xetTuyen());
            System.out.println();
        }
    }
}
