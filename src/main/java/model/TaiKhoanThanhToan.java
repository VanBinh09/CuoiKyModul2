package model;

public class TaiKhoanThanhToan extends TaiKhoanNganHang {
    private String soThe;
    private double soTien;

    public TaiKhoanThanhToan(int id, String ma, String ten, String ngayTao,
                             String soThe, double soTien) {
        super(id, ma, ten, ngayTao);
        this.soThe = soThe;
        this.soTien = soTien;
    }

    @Override
    public String toString() {
        return   id + " ," + maTaiKhoan + " ," + tenChuTaiKhoan + " ," + ngayTao + " ,"
                +  soThe + " ," +  soTien;
    }
}
