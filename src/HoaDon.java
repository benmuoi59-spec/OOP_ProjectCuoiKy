import java.io.Serializable;
import java.util.Date;

public abstract class HoaDon implements Serializable {
	    
	   
	    protected int maHoaDon;     
	    protected Date ngayHoaDon; 
	    protected String tenKhachHang;
	    protected int maPhong;    
	    protected double donGia; 

	  
	    public HoaDon() {
	        this.maHoaDon = 0;
	        this.ngayHoaDon = new Date();
	        this.tenKhachHang = "";
	        this.maPhong = 0;
	        this.donGia = 0.0;
	    }

	    public HoaDon(int _maHD, Date _ngayHD, String _tenKH, int _maPhong, double _donGia) {
	        this.maHoaDon = _maHD;
	        this.ngayHoaDon = _ngayHD;
	        this.tenKhachHang = _tenKH;
	        this.maPhong = _maPhong;
	        this.donGia = _donGia;
	    }

	    
	    public abstract double tinhTien();

	    public int getMaHoaDon() {
	        return maHoaDon;
	    }

	    public String getTenKhachHang() {
	        return tenKhachHang;
	    }
	    public int getMaPhong() {
	        return maPhong;
	    }
	    public double getDonGia() {
	        return donGia;
	    }
	}
