package QuanLyHoaDon.TinhTongSLPhong;

/**
 * Control xử lý logic gọi DAO để tính Tổng Số Lượng Hóa Đơn 
 * dựa trên loại Hóa Đơn (Giờ/Ngày).
 */
public class TinhTongSLHDControl {
    
	protected TinhTongSLHDDAO dao;
    

    public TinhTongSLHDControl(TinhTongSLHDDAO dao) {
        this.dao = dao;
    }

    public int execute() {
        return dao.tinhTongHDGio();
    }
    public int execute2() {
        return dao.tinhTongHDNgay();
    }
}