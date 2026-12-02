package vn.tlu.btl.exception;

import vn.tlu.btl.constants.ThongBaoLoi;

public class XuLyNgoaiLe {
    private XuLyNgoaiLe() {
    }

    public static void kiemTraChuoi(String giaTri) {
        if (giaTri == null || giaTri.trim().isEmpty()) {
            throw new IllegalArgumentException(ThongBaoLoi.CHUOI_TRONG.getMessage());
        }
    }

    public static void kiemTraDiem(double diem, double max) {
        if (diem < 0 || diem > max) {
            throw new IllegalArgumentException(ThongBaoLoi.DIEM_NGOAI_KHOANG.getMessage());
        }
    }

    public static void xuLyNgoaiLe(Exception e) {
        if (e instanceof IllegalArgumentException) {
            System.out.println(ThongBaoLoi.LOI_DU_LIEU.getMessage() + e.getMessage());
        } else {
            System.out.println(ThongBaoLoi.LOI_HE_THONG.getMessage() + e.getMessage());
        }
    }
}
