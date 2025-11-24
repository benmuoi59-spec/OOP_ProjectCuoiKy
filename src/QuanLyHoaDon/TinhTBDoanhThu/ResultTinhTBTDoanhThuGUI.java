package QuanLyHoaDon.TinhTBDoanhThu;

import java.awt.BorderLayout;
import java.awt.Font;
import java.text.DecimalFormat; // Dùng để định dạng số

import javax.swing.*;

public class ResultTinhTBTDoanhThuGUI extends JFrame {
	private double ketqua;
	private String loaiHD;

	public ResultTinhTBTDoanhThuGUI(double ketqua, String loaiHD) {
		this.ketqua = ketqua;
		this.loaiHD = loaiHD;

		setTitle("Kết Quả Tính Tổng Trung Bình Doanh Thu");
		setSize(500, 150);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLayout(new BorderLayout());

		// Định dạng kết quả để dễ đọc hơn
		DecimalFormat df = new DecimalFormat("#,###.## VNĐ");
		String ketQuaFormatted = df.format(ketqua);

		// Hiển thị kết quả
		JLabel lbl = new JLabel(
			"Tổng trung bình doanh thu theo HĐ " + loaiHD + " là: " + ketQuaFormatted,
			JLabel.CENTER
		);
		lbl.setFont(new Font("Arial", Font.BOLD, 16));
		add(lbl, BorderLayout.CENTER);

		// Thêm nút Đóng (Tùy chọn)
		JButton btnClose = new JButton("Đóng");
		btnClose.addActionListener(e -> dispose());
		JPanel panelSouth = new JPanel();
		panelSouth.add(btnClose);
		add(panelSouth, BorderLayout.SOUTH);

		setVisible(true);
	}
}