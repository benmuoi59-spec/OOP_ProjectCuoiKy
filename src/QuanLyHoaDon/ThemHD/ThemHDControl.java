package QuanLyHoaDon.ThemHD;

import QuanLyHoaDon.HoaDon; // Import lớp HoaDon
import QuanLyHoaDon.MemoryHDDatabase; 
import QuanLyHoaDon.ResponseData; 

// Control này chịu trách nhiệm xử lý logic nghiệp vụ Thêm Hóa Đơn
public class ThemHDControl {
	
	// GUI hiển thị kết quả
	private ThemHDResultDialogGUI resultDialogGUI = null; 
	
	// DAO để tương tác với Database
	private ThemHDDAO themHDDAO = null; 

	// Constructor nhận GUI kết quả và DAO
	public ThemHDControl(ThemHDResultDialogGUI resultDialogGUI, ThemHDDAO themHDDAO) {
		this.resultDialogGUI = resultDialogGUI;
		this.themHDDAO = themHDDAO;
	}

	/**
	 * Phương thức thực hiện việc thêm Hóa Đơn vào cơ sở dữ liệu.
	 * @param newHD Đối tượng HoaDon (có thể là HoaDonTheoGio hoặc HoaDonTheoNgay) cần thêm.
	 */
	public void execute(HoaDon newHD) {
		ResponseData resData;
		int maHD = newHD.getMaHoaDon();
		
		// 1. Kiểm tra tính hợp lệ của Mã Hóa Đơn (Đảm bảo chưa tồn tại)
		// Ta sử dụng phương thức checkMaHD1 (trả về true nếu CHƯA tồn tại) của MemoryHDDatabase
		if (MemoryHDDatabase.checkMaHD1(maHD)) {
			
			// 2. Thực hiện thêm vào Database thông qua DAO
			themHDDAO.insert(newHD);
			
			// 3. Tạo ResponseData thành công
			resData = new ResponseData("Thêm Hóa Đơn mã " + maHD + " thành công!");
			
		} else {
			// 3. Tạo ResponseData thất bại (Mã đã tồn tại)
			resData = new ResponseData("Lỗi: Mã Hóa Đơn " + maHD + " đã tồn tại. Vui lòng kiểm tra lại.");
		}
		
		// 4. Hiển thị kết quả (thành công hoặc thất bại) lên GUI
		if (resultDialogGUI != null) {
			if (resData.getThongBaoLoi() != null) {
				resultDialogGUI.showResult(false, resData.getThongBaoLoi());
			} else {
				// Nếu không có lỗi, coi là thành công
				resultDialogGUI.showResult(true, resData.getThongBaoLoi().replace(" thành công!", "") + " đã được thêm.");
			}
            
        }
	}
}