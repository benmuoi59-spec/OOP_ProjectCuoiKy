package QuanLyHoaDon.TinhTongSLPhong;

import QuanLyHoaDon.HoaDon; // Lớp cơ sở HoaDon
import QuanLyHoaDon.HoaDonTheoGio; // Lớp con Theo Giờ
import QuanLyHoaDon.HoaDonTheoNgay; // Lớp con Theo Ngày
import QuanLyHoaDon.MemoryHDDatabase; // Database static

public class TinhTongSLHDDAO {
    
    public TinhTongSLHDDAO() {
        // Constructor mặc định
    }
    
    /**
     * Tổng số lượng Hóa Đơn Theo Giờ.
     */
    public int tinhTongHDGio() {
        int count = 0;
        for (HoaDon hd : MemoryHDDatabase.getAll()) {
            if (hd instanceof HoaDonTheoGio)
                count++;
        }
        return count;
    }

    /**
     * Tổng số lượng Hóa Đơn Theo Ngày.
     */
    public int tinhTongHDNgay() {
        int count = 0;
        for (HoaDon hd : MemoryHDDatabase.getAll()) {
            if (hd instanceof HoaDonTheoNgay)
                count++;
        }
        return count;
    }
}