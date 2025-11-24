package QuanLyHoaDon.SuaHD;

import QuanLyHoaDon.HoaDon;

public interface SuaHDDAO {
	HoaDon getHDById(int maHD);
	boolean updateHD(HoaDon updatedHD);
	

}