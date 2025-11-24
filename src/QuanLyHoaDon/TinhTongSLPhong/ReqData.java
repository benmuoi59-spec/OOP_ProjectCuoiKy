package QuanLyHoaDon.TinhTongSLPhong;


public class ReqData {
    
    // Trường chung của Hóa Đơn (HoaDon)
	public int maHD;
	public String tenKH;
	public int maPhong; // Đổi kiểu từ String sang int cho maPhong
	public double donGia;
    
    // Trường để xác định loại Hóa Đơn
	public String loaiHD; // "Giờ" hoặc "Ngày"
    
    // Trường riêng biệt cho từng loại Hóa Đơn
	public int soGio;
	public int soNgay;
}