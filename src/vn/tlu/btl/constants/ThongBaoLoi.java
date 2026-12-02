package vn.tlu.btl.constants;


public enum ThongBaoLoi {
    CHUOI_TRONG("Dữ liệu không được để trống"),
    DIEM_NGOAI_KHOANG("Điểm không hợp lệ"),
    LOI_DU_LIEU("[Lỗi dữ liệu] "),
    LOI_HE_THONG("[Lỗi hệ thống] ");

    private final String message;

    ThongBaoLoi(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
