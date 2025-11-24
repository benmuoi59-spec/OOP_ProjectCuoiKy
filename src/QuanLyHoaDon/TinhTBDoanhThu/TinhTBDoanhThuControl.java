package QuanLyHoaDon.TinhTBDoanhThu;

public class TinhTBDoanhThuControl {
    
    // Đổi tên DAO để phù hợp với chức năng
    private TinhTBDoanhThuDAO dao; 

    // Constructor mặc định (khởi tạo DAO)
    public TinhTBDoanhThuControl(){
        // Giả định TinhTBDoanhThuDAO.java là lớp triển khai (implementation)
        this.dao = new TinhTBDoanhThuDAO(); 
    }

    /**
     * Thực thi tính Tổng Doanh Thu theo loại Hóa Đơn.
     * @param loaiHD Loại Hóa Đơn ("Giờ" hoặc "Ngày").
     * @return Tổng Doanh Thu tương ứng.
     */
    public double execute(String loaiHD) {
        if (loaiHD.equalsIgnoreCase("Giờ")) {
            // Giả định dao có phương thức tính Tổng Doanh Thu theo Giờ
            return dao.tinhTBTGio(); 
        } else if (loaiHD.equalsIgnoreCase("Ngày")) {
            // Giả định dao có phương thức tính Tổng Doanh Thu theo Ngày
            return dao.tinhTBTNgay(); 
        } else {
            // Trường hợp không xác định
            return 0.0;
        }
    }
    
  
}