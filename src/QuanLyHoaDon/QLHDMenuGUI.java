package QuanLyHoaDon;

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

import QuanLyHoaDon.InHD.FormInHDGUI;
import QuanLyHoaDon.InHD.InHDControl;
// Giả định FormThemHDGUI nằm trong package ThemHD
import QuanLyHoaDon.ThemHD.FormThemHDGUI;
import QuanLyHoaDon.TimKiemHD.FormTimKiemHDGUI;
import QuanLyHoaDon.TinhTBDoanhThu.FormTinhTBTDoanhThuGUI;
import QuanLyHoaDon.TinhTongSLPhong.TinhTongSLHDGUI; 

public class QLHDMenuGUI extends JFrame {
	private JMenuBar menuBar;
	
	public QLHDMenuGUI() {
		// tiêu đề
		setTitle("Quản Lý Hóa Đơn");
		// kích thước cửa sổ
		setSize(800, 700);
		// tắt chương trình
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		// cửa sổ nằm giữa màng hình
		setLocationRelativeTo(null);
		// thiết lập bố cục cho window
		setLayout(new BorderLayout()); // Không cần tạo đối tượng BorderLayout riêng
		
		// gọi hàm tạo menuBar
		khoiTaoThanhPhanWindow();
		
		setVisible(true);
	}
	
	private void khoiTaoThanhPhanWindow() {		
		// MenuBar
		menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		// Chức năng
		JMenu chucNang = new JMenu("Chuc nang");
		menuBar.add(chucNang);
		
		// menuItem của chức năng
		JMenuItem themHD = new JMenuItem("Thêm");
		chucNang.add(themHD);
		
		// GẮN SỰ KIỆN CHO NÚT "THÊM"
		themHD.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    // SỬA: Gọi FormThemHDGUI (giả định nó nằm trong package ThemHD)
                    // NÊN TRUYỀN CỬA SỔ CHA (THIS) VÀO CONSTRUCTOR CỦA FORM CON
                    new FormThemHDGUI(); // Giả định FormThemHDGUI có constructor chấp nhận JFrame/Frame
                } catch (NoClassDefFoundError ex) {
                    // Nếu form không tìm thấy hoặc chưa được biên dịch
                    JOptionPane.showMessageDialog(QLHDMenuGUI.this, "FormThemHDGUI chưa được tìm thấy (kiểm tra package và biên dịch).");
                }
            }
        });
		
		
		JMenuItem xoaHD = new JMenuItem("Xóa");
		chucNang.add(xoaHD);
		
		JMenuItem tinhItem = new JMenuItem("Tính tổng số lượng phòng");
        ActionListener tinhSLHoaDon = null;
        tinhSLHoaDon = new TinhTongSLHDListener();
        tinhItem.addActionListener(tinhSLHoaDon);
        chucNang.add(tinhItem);
        
        JMenuItem tbItem = new JMenuItem("Tính trung bình doanh thu tháng");
        ActionListener tinhTBHoaDon = null;
        tinhTBHoaDon = new TinhTBHDListener();
        tbItem.addActionListener(tinhTBHoaDon);
        chucNang.add(tbItem);
		
		
		JMenuItem suaHD = new JMenuItem("Sửa");
		chucNang.add(suaHD);
		
		JMenuItem timKiemHD = new JMenuItem("Tìm kiếm");
		chucNang.add(timKiemHD);
		
		timKiemHD.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    // Mở FormTimKiemHDGUI
                    // Nên truyền cửa sổ cha (this) để quản lý cửa sổ con tốt hơn
                    new FormTimKiemHDGUI(); 
                } catch (NoClassDefFoundError ex) {
                    JOptionPane.showMessageDialog(QLHDMenuGUI.this, "FormTimKiemHDGUI chưa được tìm thấy (kiểm tra package và biên dịch).");
                }
            }
        });
		
		JMenuItem inHD = new JMenuItem("In");
		chucNang.add(inHD);
		inHD.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // 1. Khởi tạo GUI Bảng hiển thị
                    FormInHDGUI tableGUI = new FormInHDGUI(); 
                    
                    // 2. Khởi tạo Controller và truyền GUI vào
                    InHDControl inHdControl = new InHDControl(tableGUI);
                    
                    // 3. Thực thi lệnh (lấy data từ DB và đổ vào bảng GUI)
                    inHdControl.execute(); 
                } catch (NoClassDefFoundError ex) {
                    JOptionPane.showMessageDialog(QLHDMenuGUI.this, "Các lớp InDSHD chưa được tìm thấy (kiểm tra package và biên dịch).", "Lỗi", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(QLHDMenuGUI.this, "Lỗi hệ thống khi in danh sách: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
		
		//... (các menu khác)
		JMenu tuyChon = new JMenu("Tuy chon");
		menuBar.add(tuyChon);
		
		JMenu hoTro = new JMenu("Ho tro");
		menuBar.add(hoTro);
		
		// Footer layout
		JLabel labelFooter = new JLabel("DevIot Thành Lộc ", SwingConstants.CENTER);
		add(labelFooter, BorderLayout.SOUTH);
	}
    
    // Phương thức main để chạy ứng dụng
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new QLHDMenuGUI();
        });
    }
    
    private class TinhTongSLHDListener implements ActionListener{

    	@Override
    	public void actionPerformed(ActionEvent e) {
    	    // Bỏ qua việc gọi getInstance()
    	    new TinhTongSLHDGUI().setVisible(true); 
    	}
    	
    }
    
    private class TinhTBHDListener implements ActionListener{

    	public void actionPerformed(ActionEvent e) {
    	    // Bỏ qua việc gọi getInstance()
    	    new FormTinhTBTDoanhThuGUI().setVisible(true);
    	}
    }
}
