package QuanLyHoaDon;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

// Tên lớp đã được đổi từ MemoryCXDatabase sang MemoryHDDatabase
public class MemoryHDDatabase {
    // Kiểu dữ liệu trong HashMap là Integer (MaHD) và HoaDon
    private static HashMap<Integer, HoaDon> db = new HashMap<Integer, HoaDon>();
    
    // Thêm một Hóa Đơn mới vào Database
    public static void put(HoaDon hd) {
        db.put(hd.getMaHoaDon(), hd); 
    }
    
    // Lấy tất cả Hóa Đơn
    public static ArrayList<HoaDon > getAll(){
		return new ArrayList<HoaDon>(db.values());
    }
    
    // Kiểm tra MaHD (logic cũ: trả về false nếu đã tồn tại)
    public static boolean checkMaHD(int maHD) {
		HoaDon hd = db.get(maHD);
		if(hd != null)
			return false; // Mã đã tồn tại
		
		return true; // Mã chưa tồn tại
	}
    
    public static void main(String[] args) {
		MemoryHDDatabase.getAll();
	}
	
    // Lấy Hóa Đơn theo ID (MaHD)
	public static HoaDon getCXById(int maHD) {
		HoaDon hd = null;
		hd = db.get(maHD);
		return hd;
	}
	
    // Kiểm tra xem Mã HĐ có sẵn để SỬA/XÓA không (đã tồn tại trong DB)
	public static boolean isMaHDAvailable(int maHD) {
		return db.containsKey(maHD); 
	}
    
    // Kiểm tra xem Mã HĐ có sẵn để THÊM MỚI không (CHƯA tồn tại trong DB)
    public static boolean checkMaHD1(int maHD) { // Giữ tên này theo file cũ
		return !db.containsKey(maHD);
	}
    
    // Phương thức CẬP NHẬT
    public static boolean update(HoaDon updatedHD) {
        if (db.containsKey(updatedHD.getMaHoaDon())) {
            // Sử dụng put để ghi đè (override) đối tượng cũ bằng đối tượng mới
            db.put(updatedHD.getMaHoaDon(), updatedHD);
            return true;
        }
        return false;
    }

    // Giữ phương thức này theo file cũ
	public static HoaDon getCXById1(int maHD) { 
		HoaDon hd = null;
		hd = db.get(maHD);
		return hd;
	}

	public static MemoryHDDatabase getInstance() {
		// TODO Auto-generated method stub
		return null;
	}

}