package QuanLyHoaDon.SuaHD;

import QuanLyHoaDon.HoaDon; 
import QuanLyHoaDon.HoaDonTheoGio; 
import QuanLyHoaDon.HoaDonTheoNgay; 
import QuanLyHoaDon.MemoryHDDatabase; // Dùng để kiểm tra sự tồn tại của Mã HĐ
import QuanLyHoaDon.ResponseData; // Dùng để thông báo kết quả

public class SuaHDControl {
	
	private SuaHDDAO suaHDDAO = null;
	private FormSuaHDGUI formSuaHDGUI = null; 
	
	public SuaHDControl(FormSuaHDGUI formSuaHDGUI, SuaHDDAO suaHDDAO) {
		this.formSuaHDGUI = formSuaHDGUI;
		this.suaHDDAO = suaHDDAO;
	}

	/**
	 * Tìm kiếm Hóa Đơn theo Mã HĐ để lấy dữ liệu cũ.
	 * @param maHD Mã HĐ cần tìm.
	 * @return HoaDon hoặc null nếu không tìm thấy.
	 */
	public HoaDon findHDById(int maHD) {
        // Gọi phương thức getHDById từ DAO
        return suaHDDAO.getHDById(maHD);
	}
    
    /**
     * Thực hiện cập nhật Hóa Đơn sau khi nhận dữ liệu mới từ form.
     * @param reqData Dữ liệu mới từ form (SuaHDReqData).
     */
    public void executeUpdate(SuaHDReqData reqData) {
        ResponseData resData;
        int maHD = reqData.maHoaDon;

        // 1. Kiểm tra Mã HĐ có tồn tại không (Đảm bảo Mã HĐ cũ là hợp lệ để sửa)
        if (MemoryHDDatabase.isMaHDAvailable(maHD)) { 
            
            // 2. Tạo đối tượng HoaDon mới từ ReqData
            HoaDon updatedHD = createHoaDonFromReqData(reqData);
            
            // 3. Thực hiện cập nhật qua DAO
            if (suaHDDAO.updateHD(updatedHD)) {
                resData = new ResponseData("Sửa Hóa Đơn mã " + maHD + " thành công!");
                formSuaHDGUI.showUpdateResult(resData.getThongBaoLoi());
            } else {
                // Lỗi này hiếm xảy ra nếu isMaHDAvailable là true, nhưng là lớp bảo vệ
                resData = new ResponseData("Lỗi cập nhật hệ thống cho Mã HĐ: " + maHD);
                formSuaHDGUI.showUpdateResult(resData.getThongBaoLoi());
            }
        } else {
            resData = new ResponseData("Lỗi: Mã Hóa Đơn " + maHD + " không tồn tại!");
            formSuaHDGUI.showUpdateResult(resData.getThongBaoLoi());
        }
    }
    
    /**
     * Hàm tiện ích: Chuyển đổi SuaHDReqData thành đối tượng HoaDon (Theo Giờ hoặc Theo Ngày).
     */
    private HoaDon createHoaDonFromReqData(SuaHDReqData reqData) {
        // Nếu là Hóa Đơn Theo Giờ
        if ("Gio".equals(reqData.loaiHoaDon)) {
            return new HoaDonTheoGio(
                reqData.maHoaDon, 
                reqData.ngayHoaDon, 
                reqData.tenKhachHang, 
                reqData.maPhong, 
                reqData.donGia, 
                reqData.soGioThue // Sử dụng số giờ thuê
            );
        // Nếu là Hóa Đơn Theo Ngày (Mặc định nếu không phải Giờ)
        } else { 
            return new HoaDonTheoNgay(
                reqData.maHoaDon, 
                reqData.ngayHoaDon, 
                reqData.tenKhachHang, 
                reqData.maPhong, 
                reqData.donGia, 
                reqData.soNgayThue // Sử dụng số ngày thuê
            );
        }
    }
}