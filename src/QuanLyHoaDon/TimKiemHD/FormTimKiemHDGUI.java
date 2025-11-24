package QuanLyHoaDon.TimKiemHD;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.*;

// Import các lớp nghiệp vụ từ package gốc
import QuanLyHoaDon.HoaDon;
import QuanLyHoaDon.RequestData; // Giả định DTO nằm trong package quanlyhoadon
import QuanLyHoaDon.ResponseData;
import QuanLyHoaDon.TimKiemHD.TimKiemHDControl;

public class FormTimKiemHDGUI extends JFrame implements ActionListener {
    private JComboBox<String> cmbLoaiTimKiem;
    private JTextField txtMaHoaDon;
    private JButton btnTimKiem;
    private JTable tblKetQua;
    private JLabel lblStatus;
    
    // Giả định Controller được khởi tạo ở đây
    private TimKiemHDControl controller = new TimKiemHDControl();

    public FormTimKiemHDGUI() {
        setTitle("Tìm Kiếm Hóa Đơn");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Đóng cửa sổ con

        khoiTaoThanhPhan();
        
        setVisible(true);
    }

    private void khoiTaoThanhPhan() {
        // --- Phần North: Khu vực nhập tiêu chí tìm kiếm ---
        JPanel pnlNorth = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        pnlNorth.setBorder(BorderFactory.createTitledBorder("Tiêu chí Tìm kiếm"));

        // 1. Loại tìm kiếm
        pnlNorth.add(new JLabel("Loại tìm kiếm:"));
        String[] loaiTimKiemOptions = {"Tất cả", "Theo Mã HD", "Theo Giờ", "Theo Ngày"};
        cmbLoaiTimKiem = new JComboBox<>(loaiTimKiemOptions);
        pnlNorth.add(cmbLoaiTimKiem);

        // 2. Mã Hóa đơn (Chỉ hiện khi chọn "Theo Mã HD")
        pnlNorth.add(new JLabel("Mã Hóa đơn:"));
        txtMaHoaDon = new JTextField(8);
        pnlNorth.add(txtMaHoaDon);
        
        // Cập nhật trạng thái hiển thị của txtMaHoaDon dựa trên ComboBox
        cmbLoaiTimKiem.addActionListener(e -> {
            boolean isMaHDSelected = "Theo Mã HD".equals(cmbLoaiTimKiem.getSelectedItem());
            txtMaHoaDon.setVisible(isMaHDSelected);
            txtMaHoaDon.getParent().revalidate(); // Cập nhật layout
        });
        txtMaHoaDon.setVisible(false); // Mặc định ẩn

        // 3. Nút Tìm kiếm
        btnTimKiem = new JButton("Tìm Kiếm");
        btnTimKiem.addActionListener(this);
        pnlNorth.add(btnTimKiem);

        add(pnlNorth, BorderLayout.NORTH);

        // --- Phần Center: Bảng hiển thị kết quả ---
        tblKetQua = new JTable();
        JScrollPane scrollPane = new JScrollPane(tblKetQua);
        add(scrollPane, BorderLayout.CENTER);
        
        // --- Phần South: Trạng thái ---
        lblStatus = new JLabel("Sẵn sàng tìm kiếm", SwingConstants.CENTER);
        add(lblStatus, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnTimKiem) {
            thucHienTimKiem();
        }
    }
    
    private void thucHienTimKiem() {
        String loaiTimKiem = (String) cmbLoaiTimKiem.getSelectedItem();
        String loaiReq = "";
        int maHD = 0;

        switch (loaiTimKiem) {
            case "Theo Mã HD":
                try {
                    maHD = Integer.parseInt(txtMaHoaDon.getText().trim());
                    loaiReq = "MaHD";
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Mã Hóa đơn phải là số nguyên!", "Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                break;
            case "Theo Giờ":
                loaiReq = "LoaiGio";
                break;
            case "Theo Ngày":
                loaiReq = "LoaiNgay";
                break;
            case "Tất cả":
                // Giả định RequestData(null, 0) trả về tất cả hoặc bạn định nghĩa một loại riêng
                loaiReq = "All"; 
                break;
        }

        // 1. Tạo Request DTO
        RequestData req = new RequestData(loaiReq, maHD);
        
        // 2. Gọi Controller
        lblStatus.setText("Đang tìm kiếm...");
        ResponseData res = controller.execute(req);

        // 3. Hiển thị kết quả bằng ResultTimKiemGUI
        ResultTimKiemGUI.updateTable(res, tblKetQua, lblStatus);
    }
}