package QuanLyHoaDon.TimKiemHD;

import java.util.List;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import QuanLyHoaDon.HoaDon;
import QuanLyHoaDon.ResponseData;

public class ResultTimKiemGUI {

    /**
     * Cập nhật JTable và JLabel trạng thái với dữ liệu từ ResponseData.
     * @param res Dữ liệu kết quả từ Controller.
     * @param tblKetQua Bảng cần cập nhật.
     * @param lblStatus Nhãn trạng thái cần cập nhật.
     */
    public static void updateTable(QuanLyHoaDon.ResponseData res, JTable tblKetQua, JLabel lblStatus) {
        // Định nghĩa tiêu đề cột
        String[] columnNames = {"Mã HD", "Tên KH", "Mã Phòng", "Loại HD", "Đơn Giá", "Tổng Tiền"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        if (!res.isSuccess()) {
            lblStatus.setText("LỖI: " + res.getThongBaoLoi());
            tblKetQua.setModel(model); // Xóa dữ liệu cũ
            return;
        }

        List<HoaDon> danhSach = res.getDanhSachHoaDon();
        
        if (danhSach.isEmpty()) {
            lblStatus.setText("Kết quả: Không tìm thấy hóa đơn nào.");
        } else {
            lblStatus.setText("Tìm thấy " + danhSach.size() + " hóa đơn.");
        }

        for (HoaDon hd : danhSach) {
            String loaiHD = (hd instanceof QuanLyHoaDon.HoaDonTheoGio) ? "Giờ" : "Ngày";
            
            Object[] rowData = {
                hd.getMaHoaDon(),
                hd.getTenKhachHang(),
                hd.getMaPhong(),
                loaiHD,
                String.format("%,.0f", hd.getDonGia()),
                String.format("%,.0f", hd.tinhTien()) // Sử dụng phương thức tính tiền
            };
            model.addRow(rowData);
        }
        
        tblKetQua.setModel(model);
    }
}