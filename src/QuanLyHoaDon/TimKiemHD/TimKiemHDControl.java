package QuanLyHoaDon.TimKiemHD;

import java.util.List;

import QuanLyHoaDon.HoaDon;
import QuanLyHoaDon.RequestData;
import QuanLyHoaDon.ResponseData;

public class TimKiemHDControl {
	// Controller sẽ chọn DAO (có thể dùng Dependency Injection thay vì new)
    private final TimKiemHDDAO dao = new MemoryTimKiemHDDAO();

    /**
     * Phương thức chính thực thi chức năng tìm kiếm.
     * @param req Yêu cầu tìm kiếm chứa các tiêu chí.
     * @return Kết quả tìm kiếm (danh sách hóa đơn hoặc thông báo lỗi).
     */
    public ResponseData execute(RequestData req) {
        try {
            // Thực hiện tìm kiếm thông qua DAO
            List<HoaDon> result = dao.findHoaDon(req);

            if (result.isEmpty()) {
                return new ResponseData("Không tìm thấy hóa đơn nào phù hợp.");
            }

            // Trả về kết quả thành công
            return new ResponseData(result);

        } catch (Exception e) {
            // Xử lý lỗi hệ thống hoặc database
            return new ResponseData("Lỗi hệ thống trong quá trình tìm kiếm: " + e.getMessage());
        }
    }
}

