package QuanLyHoaDon.TinhTBDoanhThu;

/**
 * Lớp tiện ích thực thi tính Trung Bình Doanh Thu cho Hóa Đơn Theo Giờ.
 */
public class TinhTBDoanhHDThuGioControl {
    
    // Đổi tên biến (nếu cần) và đảm bảo Control đã được import
    private TinhTBDoanhThuControl control; 

    public TinhTBDoanhHDThuGioControl() {
        // Khởi tạo Control chính
        control = new TinhTBDoanhThuControl();
    }

    /**
     * Thực thi tính toán Trung Bình Doanh Thu cho loại "Giờ".
     * @return Kết quả tính toán.
     */
    public double execute() {
        // Gọi phương thức execute của Control chính, truyền tham số "Giờ"
        return control.execute("Giờ");
    }
}