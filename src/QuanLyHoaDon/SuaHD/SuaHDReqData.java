package QuanLyHoaDon.SuaHD;

import java.time.LocalDate;

public class SuaHDReqData {

	// Trường chung của Hóa Đơn (HoaDon)
	public int maHoaDon; 
	public LocalDate ngayHoaDon; 
	public String tenKhachHang; 
	public int maPhong; 
	public double donGia; 
	
	// Trường để xác định loại Hóa Đơn
	public String loaiHoaDon; 
	
	// Trường riêng biệt cho từng loại Hóa Đơn
	public double soGioThue; 
	public double soNgayThue; 
}