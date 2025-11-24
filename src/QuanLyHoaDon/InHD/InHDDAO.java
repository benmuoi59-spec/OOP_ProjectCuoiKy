package QuanLyHoaDon.InHD;

import java.util.ArrayList;

import QuanLyHoaDon.HoaDon; 
import QuanLyHoaDon.MemoryHDDatabase; // Import lớp Database Hóa Đơn

public class InHDDAO {
	public ArrayList<HoaDon> getAllHD(){
		// Gọi phương thức getAll() của MemoryHDDatabase
		return MemoryHDDatabase.getAll();
	}

}