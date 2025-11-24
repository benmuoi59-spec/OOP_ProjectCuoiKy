package QuanLyHoaDon.SuaHD;

import QuanLyHoaDon.HoaDon; // Import lớp HoaDon
import QuanLyHoaDon.MemoryHDDatabase; // Import lớp Database Hóa Đơn

// Lớp này triển khai interface SuaHDDAO
public class MemorySuaHDDAO implements SuaHDDAO {

    @Override
	public HoaDon getHDById(int maHD) {
		// Sử dụng phương thức getCXById của MemoryHDDatabase
		// (giả định getCXById trong MemoryHDDatabase trả về HoaDon)
		return MemoryHDDatabase.getCXById(maHD);
	}

    @Override
    public boolean updateHD(HoaDon updatedHD) {
        // Sử dụng phương thức update của MemoryHDDatabase
        return MemoryHDDatabase.update(updatedHD);
    }
}