package QuanLyHoaDon.TinhTBDoanhThu;

/**
 * Lớp tiện ích thực thi tính Trung Bình Doanh Thu cho Hóa Đơn Theo Ngày.
 */
public class TinhTBDoanhHDThuNgayControl {
    
    // Đảm bảo Control đã được import
    private TinhTBDoanhThuControl control; 

    public TinhTBDoanhHDThuNgayControl() {
        // Khởi tạo Control chính (Giả định TinhTBDoanhThuControl đã có constructor mặc định)
        control = new TinhTBDoanhThuControl();
    }

    /**
     * Thực thi tính toán Trung Bình Doanh Thu cho loại "Ngày".
     * @return Kết quả tính toán.
     */
    public double execute() {
        // Gọi phương thức execute của Control chính, truyền tham số "Ngày"
        return control.execute("Ngày");
    }
}