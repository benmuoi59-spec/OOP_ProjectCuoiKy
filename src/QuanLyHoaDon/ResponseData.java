package QuanLyHoaDon;

import java.util.List;

public class ResponseData {
	private List<HoaDon> danhSachHoaDon;
    private String thongBaoLoi; // Nếu có lỗi

    public ResponseData(List<HoaDon> _danhSachHoaDon) {
        danhSachHoaDon = _danhSachHoaDon;
    }

    public ResponseData(String _thongBaoLoi) {
        thongBaoLoi = _thongBaoLoi;
    }

    // Getters
    public List<HoaDon> getDanhSachHoaDon() { return danhSachHoaDon; }
    public String getThongBaoLoi() { return thongBaoLoi; }

    public boolean isSuccess() {
        return thongBaoLoi == null && danhSachHoaDon != null;
    }
}
