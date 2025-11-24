package QuanLyHoaDon.TinhTongSLPhong;

import javax.swing.*;
import java.awt.*;

public class ResultTinhTongSLHDGUI extends JDialog {

	/**
	 * Constructor để hiển thị kết quả thống kê.
	 * @param message Chuỗi thông báo kết quả (ví dụ: "Tổng số lượng Hóa Đơn (Giờ): 5")
	 */
	public ResultTinhTongSLHDGUI(String message) {
		setTitle("Kết Quả Thống Kê");
		setSize(350, 150); // Tăng kích thước một chút để chứa message dài hơn
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());

		// Hiển thị message
		JLabel lbl = new JLabel(message, SwingConstants.CENTER);
		lbl.setFont(new Font("Arial", Font.BOLD, 14));
		add(lbl, BorderLayout.CENTER);

		// Nút đóng
		JButton btnClose = new JButton("Đóng");
		btnClose.addActionListener(e -> dispose());
		
		JPanel panelSouth = new JPanel(new FlowLayout(FlowLayout.CENTER));
		panelSouth.add(btnClose);
		
		add(panelSouth, BorderLayout.SOUTH);

		setModal(true); // Đặt dialog là modal
	}
}