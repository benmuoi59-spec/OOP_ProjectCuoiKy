package QuanLyHoaDon.TinhTongSLPhong; // Đổi package

import javax.swing.*;
import java.awt.*;

import QuanLyHoaDon.MemoryHDDatabase; // Giữ import cho DB

public class TinhTongSLHDGUI extends JFrame {
    
    
    public TinhTongSLHDGUI() {
        // Khởi tạo GUI
        khoiTaoGUI();
    }
    
    private void khoiTaoGUI() {
        setTitle("Thống kê tổng số lượng Hóa Đơn"); // Sửa tiêu đề
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new FlowLayout());

        String[] options = {"Giờ", "Ngày"};
        JComboBox<String> cboLoai = new JComboBox<>(options);
        add(new JLabel("Chọn loại Hóa Đơn:"));
        add(cboLoai);

        JButton btnTinh = new JButton("Tính tổng");
        btnTinh.addActionListener(e -> {
            String type = (String) cboLoai.getSelectedItem();
            

            TinhTongSLHDDAO dao = new TinhTongSLHDDAO(); 
            int kq = 0;

            if ("Giờ".equalsIgnoreCase(type)) {
                kq = dao.tinhTongHDGio(); 
            } else if ("Ngày".equalsIgnoreCase(type)) {
                kq = dao.tinhTongHDNgay(); 
            }

            new ResultTinhTongSLHDGUI("Tổng số lượng Hóa Đơn (" + type + "): " + kq).setVisible(true);
        });

        add(btnTinh);
        setVisible(true);
    }

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			new TinhTongSLHDGUI().setVisible(true);
		});
	}
}