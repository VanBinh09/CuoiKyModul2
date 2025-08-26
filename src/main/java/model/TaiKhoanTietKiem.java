package model;

public class TaiKhoanTietKiem extends TaiKhoanNganHang {
        private double soTienGui;
        private String ngayGui;
        private double laiSuat;
        private int kyHan;

        public TaiKhoanTietKiem(int id, String ma, String ten, String ngayTao,
                                double soTienGui, String ngayGui, double laiSuat, int kyHan) {
            super(id, ma, ten, ngayTao);
            this.soTienGui = soTienGui;
            this.ngayGui = ngayGui;
            this.laiSuat = laiSuat;
            this.kyHan = kyHan;
        }

        @Override
        public String toString() {
            return   id + "," +  maTaiKhoan + "," +  tenChuTaiKhoan + "," +  ngayTao + ","
                    +  soTienGui + "," + ngayGui + "," + laiSuat + "," + kyHan;
        }
}
