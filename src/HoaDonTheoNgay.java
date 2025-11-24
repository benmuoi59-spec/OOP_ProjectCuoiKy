import java.util.Date;

public class HoaDonTheoNgay extends HoaDon{
	private double soNgayThue;
	public HoaDonTheoNgay() {} ;
	public HoaDonTheoNgay(int maHD, Date ngayHD, String tenKH, int maPhong, double donGia, double _soNgayThue) {
        super(maHD, ngayHD, tenKH, maPhong, donGia); 
        soNgayThue = _soNgayThue;
	}
	@Override
	public double tinhTien() {
		double tongTien=donGia * soNgayThue;
		return tongTien;
	}
	public double setSoNgayThue()
	{
		return soNgayThue;
	}

}
