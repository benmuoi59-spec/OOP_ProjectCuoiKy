package QuanLyHoaDon.TimKiemHD;

import java.util.List;

import QuanLyHoaDon.HoaDon;
import QuanLyHoaDon.RequestData;

public interface TimKiemHDDAO {
    List<HoaDon> findHoaDon(RequestData req);
}
