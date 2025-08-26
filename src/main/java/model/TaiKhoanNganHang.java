package model;

public abstract class TaiKhoanNganHang {
    protected int id;
    protected String maTaiKhoan;
    protected String tenChuTaiKhoan;
    protected String ngayTao;

    public TaiKhoanNganHang(int id, String ma, String ten, String ngay) {
        this.id = id;
        this.maTaiKhoan = ma;
        this.tenChuTaiKhoan = ten;
        this.ngayTao = ngay;
    }

    public int getId() { return id; }
    public String getMaTaiKhoan() { return maTaiKhoan; }
    public String getTenChuTaiKhoan() { return tenChuTaiKhoan; }

    public abstract String toString();
}
