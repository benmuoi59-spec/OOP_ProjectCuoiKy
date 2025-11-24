package QuanLyHoaDon.SuaHD;

/**
 * Lớp Dữ liệu Phản Hồi (Response Data) chứa thông tin chi tiết
 * của một Hóa Đơn cũ, dùng để điền vào Form Sửa.
 */
public class ResDataSuaHD {

	public String maHD;         // Mã Hóa Đơn (tương đương maCX)
	public String ngayHD;       // Ngày Hóa Đơn (tương đương ngayDi/ngayDi)
	public String tenKH;        // Tên Khách Hàng (tương đương hoTenTX)
	public String maPhong;      // Mã Phòng (tương đương soXe)
	public String donGia;       // Đơn Giá (tương đương gia)
	public String loaiHD;       // Loại Hóa Đơn: "Gio" hoặc "Ngay" (tương đương loaiCX)
    public String soLuong;      // Số lượng chung (Số Giờ hoặc Số Ngày Thuê)
    public String soGioThue;    // Số Giờ Thuê (riêng) (tương đương soKm)
    public String soNgayThue;   // Số Ngày Thuê (riêng) (tương đương soTuyen)
	public String thanhTien;    // Thành tiền (tương đương soTien)
	
	public ResDataSuaHD() {}
    
    // Constructor đầy đủ
	public ResDataSuaHD(String maHD, String ngayHD, String tenKH, String maPhong, String donGia, 
                        String loaiHD, String soLuong, String soGioThue, String soNgayThue, String thanhTien) {
		this.maHD = maHD;
		this.ngayHD = ngayHD;
		this.tenKH = tenKH;
		this.maPhong = maPhong;
		this.donGia = donGia;
		this.loaiHD = loaiHD;
		this.soLuong = soLuong;
        this.soGioThue = soGioThue;
        this.soNgayThue = soNgayThue;
		this.thanhTien = thanhTien;
	}
}