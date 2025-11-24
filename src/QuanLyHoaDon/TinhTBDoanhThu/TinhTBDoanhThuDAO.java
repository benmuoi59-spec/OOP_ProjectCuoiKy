package QuanLyHoaDon.TinhTBDoanhThu; // Đổi package

import QuanLyHoaDon.HoaDon; // Lớp cơ sở HoaDon
import QuanLyHoaDon.HoaDonTheoGio; // Lớp con Theo Giờ
import QuanLyHoaDon.HoaDonTheoNgay; // Lớp con Theo Ngày
import QuanLyHoaDon.MemoryHDDatabase; // Database static
import java.util.ArrayList;

public class TinhTBDoanhThuDAO {
    
    // Bỏ thuộc tính 'db' và constructor có logic getInstance()
    public TinhTBDoanhThuDAO() {
        // Constructor mặc định
    }

    /**
     * Tính Trung Bình Doanh Thu (TBT) của Hóa Đơn Theo Giờ.
     */
    public double tinhTBTGio() { // Giữ nguyên tên method theo code gốc
        // Sử dụng phương thức getAll() tĩnh từ MemoryHDDatabase
        ArrayList<HoaDon> data = MemoryHDDatabase.getAll();
        double tong = 0;
        int dem = 0;

        for (HoaDon hd : data) {
            // Ép kiểu sang lớp HoaDonTheoGio
            if (hd instanceof HoaDonTheoGio) {
                // Sử dụng tinhTien() thay vì thanhTien()
                tong += hd.tinhTien(); 
                dem++;
            }
        }

        // Trả về trung bình hoặc 0 nếu không có hóa đơn nào
        return dem == 0 ? 0 : tong / dem;
    }

    /**
     * Tính Trung Bình Doanh Thu (TBT) của Hóa Đơn Theo Ngày.
     */
    public double tinhTBTNgay() { // Giữ nguyên tên method theo code gốc
        // Sử dụng phương thức getAll() tĩnh từ MemoryHDDatabase
        ArrayList<HoaDon> data = MemoryHDDatabase.getAll();
        double tong = 0;
        int dem = 0;

        for (HoaDon hd : data) {
            // Ép kiểu sang lớp HoaDonTheoNgay
            if (hd instanceof HoaDonTheoNgay) {
                // Sử dụng tinhTien() thay vì thanhTien()
                tong += hd.tinhTien();
                dem++;
            }
        }

        // Trả về trung bình hoặc 0 nếu không có hóa đơn nào
        return dem == 0 ? 0 : tong / dem;
    }
}