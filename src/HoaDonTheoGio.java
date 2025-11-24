import java.util.Date;

public class HoaDonTheoGio extends HoaDon  {
	private double soGioThue;
	public HoaDonTheoGio() {};

	public HoaDonTheoGio(int maHD, Date ngayHD, String tenKH, int maPhong, double donGia, double _soGioThue) {
        super(maHD, ngayHD, tenKH, maPhong, donGia); 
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
