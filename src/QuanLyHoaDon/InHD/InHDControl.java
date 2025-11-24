package QuanLyHoaDon.InHD;

import java.util.ArrayList;
import java.util.List;

import QuanLyHoaDon.HoaDon; // Import lớp HoaDon
import QuanLyHoaDon.MemoryHDDatabase; // Import lớp Database (giả định là nơi lấy data)
import QuanLyHoaDon.ResponseData; // Import lớp ResponseData

// Controller này chịu trách nhiệm lấy dữ liệu và gửi nó đến GUI hiển thị
public class InHDControl {
	// Không cần DAO riêng biệt nếu ta sử dụng trực tiếp MemoryHDDatabase
	// private InHDDAO inHDDAO = null; 
	private FormInHDGUI formInHDGUI = null;

	// Constructor chỉ cần FormInHDGUI vì ta lấy data trực tiếp từ MemoryHDDatabase
	public InHDControl(FormInHDGUI formInHDGUI) {
		this.formInHDGUI = formInHDGUI;
	}

	/**
	 * Thực thi chức năng: Lấy tất cả Hóa Đơn và hiển thị lên GUI.
	 */
	public void execute() {
		// 1. Lấy danh sách Hóa Đơn từ Database (sử dụng MemoryHDDatabase đã lưu)
		// Ta dùng ArrayList<HoaDon> vì getAll() của MemoryHDDatabase trả về ArrayList<HoaDon>
		ArrayList<HoaDon> dsHoaDon = MemoryHDDatabase.getAll();
		
		ResponseData resData;
		
		if(dsHoaDon != null && !dsHoaDon.isEmpty()) {	
			resData = new ResponseData(dsHoaDon);
		} else {
			// 2. Tạo ResponseData lỗi nếu danh sách rỗng
			resData = new ResponseData("Danh sách Hóa Đơn rỗng.");
		}
		
		// 3. Hiển thị dữ liệu (hoặc thông báo lỗi) lên GUI
		formInHDGUI.showData(resData);
	}
	
		
}
	