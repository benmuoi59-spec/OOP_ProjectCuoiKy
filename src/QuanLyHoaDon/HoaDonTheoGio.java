package QuanLyHoaDon;
import java.time.LocalDate;
import java.util.Date;

public class HoaDonTheoGio extends HoaDon  {
	private double soGioThue;
	public HoaDonTheoGio() {};

	public HoaDonTheoGio(int maHD, LocalDate ngayHD , String tenKH, int maphong, double donGia, double _soGioThue) {
        super(maHD, ngayHD, tenKH, maphong, donGia); 
        soGioThue = _soGioThue;
        }	
	@Override 
	public double tinhTien() {
		double tongTien =donGia *soGioThue;
		return tongTien;
	}
	public double setSoGioThue()
	{
		return soGioThue;
	}

}
