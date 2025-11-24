package QuanLyHoaDon.ThemHD;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class ThemHDResultDialogGUI extends JDialog {
    
    private JLabel labelStatus; // Hiển thị trạng thái (Thành công/Thất bại)
    private JLabel labelMessage; // Hiển thị thông báo chi tiết
    private JButton btnClose;

    /**
     * Constructor
     * @param parent Cửa sổ cha (thường là FormThemHDGUI hoặc QLHDMenuGUI)
     */
    public ThemHDResultDialogGUI(JFrame parent) {
        super(parent, "Kết Quả Thêm Hóa Đơn", true); // true cho modal dialog
        khoiTaoThanhPhan();
        
        setSize(400, 200);
        setLocationRelativeTo(parent); // Hiển thị ở giữa cửa sổ cha
    }

    private void khoiTaoThanhPhan() {
        // Sử dụng BorderLayout cho Dialog chính
        setLayout(new BorderLayout(10, 10)); // Khoảng cách 10px

        // --- Panel Status (CENTER) ---
        JPanel panelCenter = new JPanel(new BorderLayout());
        
        labelStatus = new JLabel("", SwingConstants.CENTER);
        labelStatus.setFont(new Font("Arial", Font.BOLD, 18));
        labelStatus.setPreferredSize(new Dimension(380, 40));
        panelCenter.add(labelStatus, BorderLayout.NORTH);
        
        labelMessage = new JLabel("", SwingConstants.CENTER);
        labelMessage.setFont(new Font("Arial", Font.PLAIN, 14));
        panelCenter.add(labelMessage, BorderLayout.CENTER);
        
        add(panelCenter, BorderLayout.CENTER);

        // --- Panel Button (SOUTH) ---
        JPanel panelSouth = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnClose = new JButton("Đóng");
        btnClose.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // Đóng dialog
            }
        });
        panelSouth.add(btnClose);
        add(panelSouth, BorderLayout.SOUTH);
        
        // Thêm khoảng đệm (padding)
        add(new JPanel(), BorderLayout.NORTH);
        add(new JPanel(), BorderLayout.WEST);
        add(new JPanel(), BorderLayout.EAST);
    }
    

    public void showResult(boolean success, String message) {
        if (success) {
            labelStatus.setText("THÀNH CÔNG 🎉");
            labelStatus.setForeground(new Color(0, 128, 0)); // Xanh lá đậm
        } else {
            labelStatus.setText("THẤT BẠI ❌");
            labelStatus.setForeground(Color.RED);
        }
        
        labelMessage.setText(message);
        setVisible(true); // Hiển thị Dialog
    }

    // Ví dụ chạy thử
    public static void main(String[] args) {
        JFrame parent = new JFrame("Parent Frame");
        parent.setSize(600, 400);
        parent.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        parent.setLocationRelativeTo(null);
        parent.setVisible(true);

        ThemHDResultDialogGUI dialog = new ThemHDResultDialogGUI(parent);
        // dialog.showResult(true, "Thêm Hóa Đơn mã 1001 thành công!");
        dialog.showResult(false, "Lỗi: Mã Hóa Đơn 1002 đã tồn tại.");
    }
}