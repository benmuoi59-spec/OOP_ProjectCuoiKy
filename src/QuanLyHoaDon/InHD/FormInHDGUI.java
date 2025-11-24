package QuanLyHoaDon.InHD; 

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; // Cần thiết
import java.awt.event.MouseAdapter; // Cần thiết
import java.awt.event.MouseEvent; // Cần thiết
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import QuanLyHoaDon.HoaDon; 
import QuanLyHoaDon.HoaDonTheoGio; 
import QuanLyHoaDon.HoaDonTheoNgay; 
import QuanLyHoaDon.ResponseData; 
import QuanLyHoaDon.SuaHD.FormSuaHDGUI; // <<< CẦN IMPORT NÀY

public class FormInHDGUI extends JFrame {
	private JTable table = null;
    private DefaultTableModel tableModel; // Khai báo thêm model
    
    // Khai báo các thành phần cho menu chuột phải
    private JPopupMenu popupMenu; 
    private JMenuItem menuItemSua; 

	private String[] columns = { "Mã HĐ", "Ngày HĐ", "Tên KH", "Mã Phòng",
			"Đơn giá", "Loại HĐ", "SL (Giờ/Ngày)", "Thành tiền" };
    
	// Trong FormInHDGUI.java

	// Sửa Constructor:
	public FormInHDGUI() {
	    setTitle("Danh Sách Hóa Đơn");
	    setLayout(new BorderLayout());
	    setSize(900, 500); 
	    setLocationRelativeTo(null);
	    khoiTaoPopupMenu(); // <<< GỌI KHỞI TẠO POPUP MENU
	    setVisible(true); 
	}

	// Phương thức khoiTaoPopupMenu (Giữ nguyên code của bạn):
	private void khoiTaoPopupMenu() {
	    popupMenu = new JPopupMenu();
	    menuItemSua = new JMenuItem("Sửa");
	    
	    popupMenu.add(menuItemSua);
	    
	    // Gắn sự kiện cho nút Sửa
	    menuItemSua.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            suaHoaDonDaChon(); // Gọi phương thức xử lý sự kiện
	        }
	    });
	}
	// Trong FormInHDGUI.java
	public void showData(ResponseData resData) {
	    if (resData.isSuccess()) { 
	        List<HoaDon> dsHoaDon = resData.getDanhSachHoaDon(); 
	        
	        Object[][] data = toTableData(dsHoaDon);
	        
	        // Dùng DefaultTableModel để dễ dàng cập nhật
	        DefaultTableModel model = new DefaultTableModel(data, columns); 
	        
	        if (table == null) {
	            table = new JTable(model);

	            // <<< GẮN MOUSE LISTENER TẠI ĐÂY >>>
	            table.addMouseListener(new MouseAdapter() {
	                public void mouseReleased(MouseEvent e) {
	                    if (e.isPopupTrigger()) { 
	                        // Chọn dòng hiện tại nếu chuột phải được click trên một dòng
	                        int r = table.rowAtPoint(e.getPoint());
	                        if (r >= 0 && r < table.getRowCount()) {
	                            table.setRowSelectionInterval(r, r);
	                        } else {
	                            table.clearSelection();
	                        }

	                        popupMenu.show(e.getComponent(), e.getX(), e.getY());
	                    }
	                }
	            });
	            // <<< KẾT THÚC GẮN MOUSE LISTENER >>>

	            JScrollPane scroll = new JScrollPane(table);
	            add(scroll, BorderLayout.CENTER);
	        } else {
	            // Nếu table đã tồn tại, chỉ cần cập nhật model
	            table.setModel(model); 
	        }
	        
	        revalidate();
	        repaint();
	        
	    } else {
	        JOptionPane.showMessageDialog(this, "Không có dữ liệu hoặc lỗi: " + resData.getThongBaoLoi(), "Thông báo", JOptionPane.INFORMATION_MESSAGE);
	    }
	}
	private Object[][] toTableData(List<HoaDon> ds) {
	    // Khởi tạo mảng 2 chiều với số dòng = số lượng Hóa Đơn, số cột = columns.length (8)
	    Object[][] data = new Object[ds.size()][columns.length]; 
	    
	    for (int i = 0; i < ds.size(); i++) {
	        HoaDon hd = ds.get(i);
	        
	        // Dữ liệu chung cho mọi loại hóa đơn
	        data[i][0] = hd.getMaHoaDon();          // Mã HĐ
	        // LƯU Ý: Phải có public getter cho ngayHoaDon trong HoaDon.java để dòng này hoạt động
	        data[i][1] = "Ngày HĐ";                 // Placeholder: hd.getNgayHoaDon().toString()
	        data[i][2] = hd.getTenKhachHang();      // Tên KH
	        data[i][3] = hd.getMaPhong();           // Mã Phòng
	        data[i][4] = hd.getDonGia();            // Đơn giá
	        
	        // Dữ liệu riêng biệt và tính Thành tiền
	        if (hd instanceof HoaDonTheoGio) {
	            HoaDonTheoGio hdG = (HoaDonTheoGio) hd;
	            data[i][5] = "Giờ";                                 // Loại HĐ
	            data[i][6] = hdG.setSoGioThue();                    // Số giờ thuê (Giả định setSoGioThue là getter)
	            data[i][7] = hdG.tinhTien();                        // Thành tiền
	        } else if (hd instanceof HoaDonTheoNgay) {
	            HoaDonTheoNgay hdN = (HoaDonTheoNgay) hd;
	            data[i][5] = "Ngày";                                // Loại HĐ
	            data[i][6] = hdN.setSoNgayThue();                   // Số ngày thuê (Giả định setSoNgayThue là getter)
	            data[i][7] = hdN.tinhTien();                        // Thành tiền
	        } else {
	            // Trường hợp không xác định
	            data[i][5] = "Không xác định";
	            data[i][6] = 0.0;
	            data[i][7] = hd.tinhTien();
	        }
	    }
	    return data;
	}
	// Thêm vào FormInHDGUI.java

	private void suaHoaDonDaChon() {
	    // 1. Lấy chỉ mục dòng đang được chọn
	    int selectedRow = table.getSelectedRow(); 
	    
	    if (selectedRow != -1) {
	        try {
	 
	            int maHD = Integer.parseInt(table.getValueAt(selectedRow, 0).toString());      
	            new FormSuaHDGUI(this, maHD); 
	        } catch (NumberFormatException ex) {
	            JOptionPane.showMessageDialog(this, "Lỗi định dạng Mã Hóa Đơn (cột đầu tiên).", "Lỗi", JOptionPane.ERROR_MESSAGE);
	        } catch (NoClassDefFoundError ex) {
	            JOptionPane.showMessageDialog(this, "Lỗi: Không tìm thấy lớp FormSuaHDGUI. Hãy kiểm tra import và package.", "Lỗi", JOptionPane.ERROR_MESSAGE);
	        } catch (Exception ex) {
	            JOptionPane.showMessageDialog(this, "Lỗi khi mở form Sửa: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
	        }
	    } else {
	        JOptionPane.showMessageDialog(this, "Vui lòng chọn một Hóa Đơn để Sửa.", "Thông báo", JOptionPane.WARNING_MESSAGE);
	    }
	}
}