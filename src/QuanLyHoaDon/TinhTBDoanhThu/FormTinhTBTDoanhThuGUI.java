package QuanLyHoaDon.TinhTBDoanhThu; 

import javax.swing.*;
import java.awt.event.*;
import java.awt.*; 

public class FormTinhTBTDoanhThuGUI extends JFrame {
    private JComboBox<String> cboLoaiHD;
    private JButton btnTinh;
    
    // Khai báo và khởi tạo Control một lần
    private TinhTBDoanhThuControl tinhTBControl; 

    public FormTinhTBTDoanhThuGUI() {
        // Khởi tạo Control tại đây
        this.tinhTBControl = new TinhTBDoanhThuControl();
        
        setTitle("Tính Tổng Doanh Thu"); 
        setSize(400, 200);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel lblLoaiHD = new JLabel("Loại hóa đơn:");
        lblLoaiHD.setBounds(50, 40, 100, 25);
        add(lblLoaiHD);

        cboLoaiHD = new JComboBox<>(new String[]{"Giờ", "Ngày"});
        cboLoaiHD.setBounds(160, 40, 150, 25);
        add(cboLoaiHD);

        btnTinh = new JButton("Tính");
        btnTinh.setBounds(140, 90, 100, 30);
        add(btnTinh);

        btnTinh.addActionListener(new ActionListener() {
        	@Override
            public void actionPerformed(ActionEvent e) {
                String loaiHD = (String) cboLoaiHD.getSelectedItem();
                double ketqua = 0.0;

                
                try {
                    ketqua = tinhTBControl.execute(loaiHD);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(FormTinhTBTDoanhThuGUI.this, 
                        "Lỗi khi tính toán: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                new ResultTinhTBTDoanhThuGUI(ketqua, loaiHD);
            }
        });

        setVisible(true);
    }
}