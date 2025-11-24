package QuanLyHoaDon.ThemHD;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date; // SỬ DỤNG java.util.Date
import java.time.LocalDate;
import java.time.ZoneId; // Cần cho chuyển đổi Date

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import QuanLyHoaDon.HoaDon;
import QuanLyHoaDon.HoaDonTheoGio;
import QuanLyHoaDon.HoaDonTheoNgay;
import QuanLyHoaDon.MemoryHDDatabase;


public class FormThemHDGUI extends JFrame {
	private JTextField txtMa, txtTenKH, txtMaPhong, txtDonGia, txtSoGio, txtSoNgay;
    private JComboBox<String> cboLoai;
    private JButton btnLuu;
    
	public FormThemHDGUI() {
		// ... (Constructor body giữ nguyên, chỉ thêm mã) ...
		setTitle("Thêm Hóa Đơn");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(8, 2, 5, 5));

        add(new JLabel("Mã hóa đơn:"));
        txtMa = new JTextField();
        add(txtMa);

        add(new JLabel("Tên khách hàng:"));
        txtTenKH = new JTextField();
        add(txtTenKH);

        add(new JLabel("Mã phòng:"));
        txtMaPhong = new JTextField();
        add(txtMaPhong);

        add(new JLabel("Đơn giá:"));
        txtDonGia = new JTextField();
        add(txtDonGia);

        add(new JLabel("Loại hóa đơn:"));
        cboLoai = new JComboBox<>(new String[]{"Theo giờ", "Theo ngày"});
        add(cboLoai);

        add(new JLabel("Số giờ (nếu thuê giờ):"));
        txtSoGio = new JTextField();
        add(txtSoGio);

        add(new JLabel("Số ngày (nếu thuê ngày):"));
        txtSoNgay = new JTextField();
        add(txtSoNgay);

        btnLuu = new JButton("Lưu hóa đơn");
        add(new JLabel(""));
        add(btnLuu);

        btnLuu.addActionListener(new LuuHDListener());
        setVisible(true);
	}
	
	private class LuuHDListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                // 1. Đọc và chuyển đổi dữ liệu
                int ma = Integer.parseInt(txtMa.getText());
                String ten = txtTenKH.getText();
                // Sửa: Chuyển Mã phòng sang int
                int phong = Integer.parseInt(txtMaPhong.getText()); 
                double gia = Double.parseDouble(txtDonGia.getText());
                String loai = cboLoai.getSelectedItem().toString();

                // Chuyển đổi LocalDate.now() sang java.util.Date
                Date ngayHD = Date.from(
                     LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant()
                );

                // 2. Kiểm tra ràng buộc (Giả sử checkMaHD trả về true nếu mã KHÔNG tồn tại)
                // Lệnh if (!MemoryHDDatabase.checkMaHD(ma)) là đúng logic nếu hàm trả về true khi mã CÓ tồn tại.
                if (MemoryHDDatabase.checkMaHD(ma) == false) { 
                    JOptionPane.showMessageDialog(null, "Mã hóa đơn đã tồn tại!");
                    return;
                }

                HoaDon hd = null;
                if (loai.equals("Theo giờ")) {
                    // Sửa: Dùng double cho số giờ và gọi constructor đầy đủ tham số
                    double gio = Double.parseDouble(txtSoGio.getText()); 
                    // GỌI CONSTRUCTOR ĐẦY ĐỦ THAM SỐ
                    hd = new HoaDonTheoGio(ma, LocalDate.now(), ten, phong, gia, gio); 
                } else {
                    int ngay = Integer.parseInt(txtSoNgay.getText());
                    // GỌI CONSTRUCTOR ĐẦY ĐỦ THAM SỐ
                    hd = new HoaDonTheoNgay(ma, LocalDate.now(), ten, phong, gia, ngay);
                }

                // 3. Lưu và thông báo
                MemoryHDDatabase.put(hd);
                JOptionPane.showMessageDialog(null, "Đã thêm hóa đơn thành công!");
                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Lỗi: Vui lòng nhập số hợp lệ vào các trường số (Mã, Phòng, Đơn giá, Giờ/Ngày)!");
            } catch (Exception ex) {
                // Lỗi khác (ví dụ: Constructor không tồn tại, Put lỗi)
                JOptionPane.showMessageDialog(null, "Lỗi hệ thống trong quá trình thêm: " + ex.getMessage());
                ex.printStackTrace();
            }
        }
    } // <--- Sửa: Thêm dấu đóng ngoặc nhọn bị thiếu

}