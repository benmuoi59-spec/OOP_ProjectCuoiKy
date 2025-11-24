package QuanLyHoaDon;

public class RequestData {
	    private String loaiTimKiem; // "MaHD" | "LoaiGio" | "LoaiNgay"
	    private int maHoaDon;
	    // ... Thêm các thuộc tính cho các tiêu chí tìm kiếm khác (ví dụ: ngày, tên KH)

	    public RequestData(String loaiTimKiem, int maHoaDon) {
	        this.loaiTimKiem = loaiTimKiem;
	        this.maHoaDon = maHoaDon;
	    }

	    // Getters
	    public String getLoaiTimKiem() { return loaiTimKiem; }
	    public int getMaHoaDon() { return maHoaDon; }
}
