package QuanLyHoaDon.SuaHD;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.*;

import QuanLyHoaDon.HoaDon;
import QuanLyHoaDon.HoaDonTheoGio;
import QuanLyHoaDon.HoaDonTheoNgay;
import QuanLyHoaDon.InHD.FormInHDGUI;
import QuanLyHoaDon.SuaHD.SuaHDReqData;
import QuanLyHoaDon.SuaHD.MemorySuaHDDAO;

public class FormSuaHDGUI extends JDialog {
	private int maHDDaChon;
    private FormInHDGUI parentGUI; 
    private SuaHDControl suaHDControl;
    private SuaHDDAO suaHDDAO;

    // Các thành phần GUI (được sửa từ ChiTietCXGUI)
    private JLabel lblMaHD, lblNgayHD, lblTenKH, lblMaPhong,
    lblDonGia, lblLoaiHD, lblSoLuong, lblEmpty;
    
	private JTextField txtMaHD, txtNgayHD, txtTenKH, 
    txtMaPhong, txtDonGia, txtSoLuong;
    
    private JRadioButton rdoGio, rdoNgay;
    private ButtonGroup bgLoaiHD;
    private JButton btnLuu, btnHuy;

	/**
	 * Constructor được gọi từ FormInHDGUI
	 * @param parent Cửa sổ cha (FormInHDGUI)
	 * @param maHD Mã HĐ được chọn để sửa
	 */
	public FormSuaHDGUI(FormInHDGUI parent, int maHD) {
		super(parent, "Sửa Hóa Đơn Mã: " + maHD, true);
		this.maHDDaChon = maHD;
        this.parentGUI = parent;
        
        // Khởi tạo Control và DAO
        this.suaHDDAO = new MemorySuaHDDAO();
        this.suaHDControl = new SuaHDControl(this, suaHDDAO); // Truyền 'this' cho Control

		setSize(550, 450);
		setLocationRelativeTo(parent);
		// Sử dụng Layout phù hợp
        setLayout(new BorderLayout(10, 10)); 
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        
		initComponents();
        loadData(maHD); // Tải dữ liệu cũ
		
		setVisible(true);
	}
	
	private void initComponents() {
		// Panel chứa các trường nhập liệu (sử dụng GridLayout)
		JPanel panelInput = new JPanel(new GridLayout(8, 2, 10, 10));
        
		// 1. Mã HĐ
		lblMaHD = new JLabel("Mã HĐ:", SwingConstants.RIGHT);
		txtMaHD = new JTextField(String.valueOf(maHDDaChon));
		txtMaHD.setEditable(false); // KHÔNG cho sửa Mã HĐ
		panelInput.add(lblMaHD);
		panelInput.add(txtMaHD);

		// 2. Ngày HĐ
		lblNgayHD = new JLabel("Ngày HĐ (YYYY-MM-DD):", SwingConstants.RIGHT);
		txtNgayHD = new JTextField();
		panelInput.add(lblNgayHD);
		panelInput.add(txtNgayHD);

		// 3. Tên KH
		lblTenKH = new JLabel("Tên Khách Hàng:", SwingConstants.RIGHT);
		txtTenKH = new JTextField();
		panelInput.add(lblTenKH);
		panelInput.add(txtTenKH);

		// 4. Mã Phòng
		lblMaPhong = new JLabel("Mã Phòng:", SwingConstants.RIGHT);
		txtMaPhong = new JTextField();
		panelInput.add(lblMaPhong);
		panelInput.add(txtMaPhong);

		// 5. Đơn Giá
		lblDonGia = new JLabel("Đơn Giá:", SwingConstants.RIGHT);
		txtDonGia = new JTextField();
		panelInput.add(lblDonGia);
		panelInput.add(txtDonGia);
		
		// 6. Loại HĐ (Radio Button)
		lblLoaiHD = new JLabel("Loại HĐ:", SwingConstants.RIGHT);
		JPanel panelLoaiHD = new JPanel(new FlowLayout(FlowLayout.LEFT));
		rdoGio = new JRadioButton("Theo Giờ");
		rdoNgay = new JRadioButton("Theo Ngày");
		bgLoaiHD = new ButtonGroup();
		bgLoaiHD.add(rdoGio);
		bgLoaiHD.add(rdoNgay);
		panelLoaiHD.add(rdoGio);
		panelLoaiHD.add(rdoNgay);
		panelInput.add(lblLoaiHD);
		panelInput.add(panelLoaiHD);

		// 7. Số Lượng (Giờ/Ngày)
		lblSoLuong = new JLabel("Số Lượng Thuê:", SwingConstants.RIGHT); // Label sẽ được cập nhật
		txtSoLuong = new JTextField();
		panelInput.add(lblSoLuong);
		panelInput.add(txtSoLuong);
        
        // Gắn sự kiện cập nhật Label Số Lượng
        rdoGio.addActionListener(e -> lblSoLuong.setText("Số Giờ Thuê:"));
        rdoNgay.addActionListener(e -> lblSoLuong.setText("Số Ngày Thuê:"));

        add(panelInput, BorderLayout.NORTH); // Đặt panel nhập liệu lên trên
		
		// Panel nút bấm
		JPanel panelButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
		btnLuu = new JButton("Lưu Thay Đổi");
		btnHuy = new JButton("Hủy");
		
		btnLuu.addActionListener(e -> actionLuu());
		btnHuy.addActionListener(e -> dispose());
        
        panelButtons.add(btnLuu);
		panelButtons.add(btnHuy);
        
        add(panelButtons, BorderLayout.SOUTH);
	}
    
    /**
     * Tải dữ liệu Hóa Đơn cũ từ Database và điền vào form.
     */
    private void loadData(int maHD) {
        HoaDon hd = suaHDControl.findHDById(maHD);
        if (hd == null) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy Hóa Đơn mã " + maHD, "Lỗi", JOptionPane.ERROR_MESSAGE);
            dispose();
            return;
        }

        try {
            // Điền dữ liệu chung
            // Lưu ý: Yêu cầu HoaDon.java phải có public LocalDate getNgayHoaDon()
            txtNgayHD.setText(hd.getNgayHoaDon().toString()); 
            txtTenKH.setText(hd.getTenKhachHang());
            txtMaPhong.setText(String.valueOf(hd.getMaPhong()));
            txtDonGia.setText(String.valueOf(hd.getDonGia()));
            
            // Điền dữ liệu riêng biệt và chọn Radio Button
            if (hd instanceof HoaDonTheoGio) {
                HoaDonTheoGio hdG = (HoaDonTheoGio) hd;
                rdoGio.setSelected(true);
                lblSoLuong.setText("Số Giờ Thuê:");
                // Lưu ý: setSoGioThue() nên là getSoGioThue()
                txtSoLuong.setText(String.valueOf(hdG.setSoGioThue())); 
            } else if (hd instanceof HoaDonTheoNgay) {
                HoaDonTheoNgay hdN = (HoaDonTheoNgay) hd;
                rdoNgay.setSelected(true);
                lblSoLuong.setText("Số Ngày Thuê:");
                // Lưu ý: setSoNgayThue() nên là getSoNgayThue()
                txtSoLuong.setText(String.valueOf(hdN.setSoNgayThue())); 
            }
        } catch (Exception e) {
             JOptionPane.showMessageDialog(this, "Lỗi đọc dữ liệu Hóa Đơn: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Xử lý sự kiện khi nhấn nút Lưu Thay Đổi.
     */
    private void actionLuu() {
        try {
            // 1. Thu thập dữ liệu từ form
            SuaHDReqData reqData = new SuaHDReqData();
            
            reqData.maHoaDon = maHDDaChon; // Giữ nguyên Mã HĐ cũ
            reqData.ngayHoaDon = LocalDate.parse(txtNgayHD.getText().trim());
            reqData.tenKhachHang = txtTenKH.getText().trim();
            reqData.maPhong = Integer.parseInt(txtMaPhong.getText().trim());
            reqData.donGia = Double.parseDouble(txtDonGia.getText().trim());
            
            double soLuong = Double.parseDouble(txtSoLuong.getText().trim());
            
            if (rdoGio.isSelected()) {
                reqData.loaiHoaDon = "Gio";
                reqData.soGioThue = soLuong;
            } else if (rdoNgay.isSelected()) {
                reqData.loaiHoaDon = "Ngay";
                reqData.soNgayThue = soLuong;
            } else {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn Loại Hóa Đơn (Theo Giờ/Theo Ngày).", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 2. Gọi Control để cập nhật
            suaHDControl.executeUpdate(reqData);
            
            // Đóng dialog sau khi xử lý lưu
            dispose();
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Lỗi định dạng số (Mã phòng, Đơn giá, Số lượng). Vui lòng nhập số hợp lệ.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Lỗi định dạng ngày. Vui lòng nhập theo định dạng YYYY-MM-DD.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi không xác định: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Phương thức hiển thị kết quả cập nhật (được gọi từ Control)
     */
    public void showUpdateResult(String message) {
        JOptionPane.showMessageDialog(this, message, "Kết Quả Sửa", JOptionPane.INFORMATION_MESSAGE);
        
        // Nếu sửa thành công, gọi phương thức refresh của cửa sổ cha
        if (message.contains("thành công") && parentGUI != null) {
             // FormInHDGUI cần phải có tham chiếu đến InHDControl để thực hiện refresh
             // Ta sẽ bỏ qua logic refresh ở đây vì thiếu tham chiếu trực tiếp đến InHDControl
             // Người dùng sẽ cần tự refresh bằng cách đóng/mở lại FormInHDGUI (nếu không truyền Control)
        }
    }
}