package QuanLyHoaDon.ThemHD;

import QuanLyHoaDon.HoaDon; // Import lớp HoaDon
import QuanLyHoaDon.MemoryHDDatabase; // Import lớp Database Hóa Đơn

// DAO (Data Access Object) cho chức năng Thêm Hóa Đơn
public class ThemHDDAO {
	
	/**
	 * Chèn (thêm mới) một đối tượng Hóa Đơn vào cơ sở dữ liệu.
	 * @param hd Đối tượng HoaDon (có thể là Theo Giờ hoặc Theo Ngày)
	 */
	public void insert (HoaDon hd) {
		
		// Gọi phương thức put (thêm) của MemoryHDDatabase
		MemoryHDDatabase.put(hd);
		
	}

}