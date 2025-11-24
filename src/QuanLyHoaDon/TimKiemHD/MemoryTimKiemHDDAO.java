package QuanLyHoaDon.TimKiemHD;

import java.util.List;
import java.util.stream.Collectors;

import QuanLyHoaDon.HoaDon;
import QuanLyHoaDon.HoaDonTheoGio;
import QuanLyHoaDon.HoaDonTheoNgay;
import QuanLyHoaDon.MemoryHDDatabase;
import QuanLyHoaDon.RequestData;

public class MemoryTimKiemHDDAO implements TimKiemHDDAO {
    private MemoryHDDatabase db = new MemoryHDDatabase(); // Sử dụng Mock DB

    @Override
    public List<HoaDon> findHoaDon(RequestData req) {
        // Lấy tất cả hóa đơn từ database
        List<HoaDon> allHoaDon = db.getAll();

        // Xử lý logic tìm kiếm
        if ("MaHD".equals(req.getLoaiTimKiem())) {
            // Tìm kiếm theo mã hóa đơn
            HoaDon hd = db.getCXById(req.getMaHoaDon());
            return hd != null ? List.of(hd) : List.of();

        } else if ("LoaiGio".equals(req.getLoaiTimKiem())) {
            // Lọc hóa đơn theo giờ
            return allHoaDon.stream()
                            .filter(hd -> hd instanceof HoaDonTheoGio)
                            .collect(Collectors.toList());

        } else if ("LoaiNgay".equals(req.getLoaiTimKiem())) {
            // Lọc hóa đơn theo ngày
            return allHoaDon.stream()
                            .filter(hd -> hd instanceof HoaDonTheoNgay)
                            .collect(Collectors.toList());
        }

        // Trường hợp tìm kiếm tất cả (hoặc không xác định)
        return allHoaDon;
    }
}
