package QuanLyHoaDon.TinhTongSLPhong;

/**
 * Lớp con xử lý tính Tổng Số Lượng Hóa Đơn Theo Giờ
 */
public class TongSLHDGioControl extends TinhTongSLHDControl {
	 public TongSLHDGioControl(TinhTongSLHDDAO dao) {
        // Gọi constructor của lớp cha
        super(dao); 
    }

   
    @Override
    public int execute() {
        // Gọi phương thức DAO đã được đổi tên (tinhTongHDGio)
        return dao.tinhTongHDGio(); 
    }
}