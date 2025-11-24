import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

import QuanLyHoaDon.ThemHD.FormThemHDGUI;


public class QLHDMenuGUI extends JFrame {
	private JMenuBar menuBar; 
	
	public QLHDMenuGUI() {
		// tiêu đề
		setTitle("Quản Lý Hóa Đơn Khách Sạn Tình Yêu");
		// kích thước cửa sổ
		setSize(800, 700);
		// tắt chương trình
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		//hiện thị
		//cửa số nằm giữa màng hình
		setLocationRelativeTo(null);
		//thiết lập bố cục cho window 
		BorderLayout bl = new BorderLayout();
		setLayout(bl);
		//gọi hàm tạo menuBar
		khoiTaoThanhPhanWindow();
		//
		setVisible(true);
		
	}
	private void khoiTaoThanhPhanWindow() {		
		// MenuBar
		menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		//Chức năng
		JMenu chucNang = new JMenu("Chuc nang");
		menuBar.add(chucNang);
		//menuItem của chức năng
		JMenuItem themHD = new JMenuItem("Thêm");
		chucNang.add(themHD);
		JMenuItem xoaHD = new JMenuItem("Xóa");
		chucNang.add(xoaHD);
		JMenuItem suaHD = new JMenuItem("Sửa");
		chucNang.add(suaHD);
		JMenuItem timKiemHD = new JMenuItem("Tìm kiếm");
		chucNang.add(timKiemHD);
		JMenuItem inHD = new JMenuItem("In");
		chucNang.add(inHD);
		
		//
		JMenu tuyChon = new JMenu("Tuy chon");
		menuBar.add(tuyChon);
		//
		JMenu hoTro = new JMenu("Ho tro");
		menuBar.add(hoTro);	
		// Footer layout
		JLabel labelFooter = new JLabel("DevIot Thành Lộc ", SwingConstants.CENTER);
		add(labelFooter, BorderLayout.SOUTH);
	}
}
