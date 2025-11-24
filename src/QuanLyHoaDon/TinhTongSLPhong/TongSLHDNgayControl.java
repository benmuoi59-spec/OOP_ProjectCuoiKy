package QuanLyHoaDon.TinhTongSLPhong;

/**
 * Lớp con xử lý tính Tổng Số Lượng Hóa Đơn Theo Ngày
 */
public class TongSLHDNgayControl extends TinhTongSLHDControl {
    
	

	public TongSLHDNgayControl(TinhTongSLHDDAO dao) {
		super(dao);
		// TODO Auto-generated constructor stub
	}
    @Override
    public int execute() {
        return dao.tinhTongHDNgay();
    }
}