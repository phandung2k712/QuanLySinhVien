package model;

public class Diem {

    private int maDiem;
    private String maSV;
    private String hoTenSV;
    private String lop;
    private String maMH;
    private String tenMH;
    private double diemLan1;
    private double diemLan2;
    private double diemCuoiKy;
    private double diemTongKet;
    private String xepLoai;

    public Diem() {
    }

    public Diem(String maSV, String maMH, double diemLan1, double diemLan2, double diemCuoiKy) {
        this.maSV = maSV;
        this.maMH = maMH;
        this.diemLan1 = diemLan1;
        this.diemLan2 = diemLan2;
        this.diemCuoiKy = diemCuoiKy;
        tinhDiemVaXepLoai();
    }

    public final void tinhDiemVaXepLoai() {
        double tong = (diemLan1 + diemLan2 * 2.0 + diemCuoiKy * 3.0) / 6.0;
        this.diemTongKet = Math.round(tong * 100.0) / 100.0;

        if (this.diemTongKet >= 8.0) {
            this.xepLoai = "Giỏi";
        } else if (this.diemTongKet >= 6.5) {
            this.xepLoai = "Khá";
        } else if (this.diemTongKet >= 5.0) {
            this.xepLoai = "Trung bình";
        } else {
            this.xepLoai = "Yếu";
        }
    }

    public int getMaDiem() {
        return maDiem;
    }

    public void setMaDiem(int maDiem) {
        this.maDiem = maDiem;
    }

    public String getMaSV() {
        return maSV;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public String getHoTenSV() {
        return hoTenSV;
    }

    public void setHoTenSV(String hoTenSV) {
        this.hoTenSV = hoTenSV;
    }

    public String getLop() {
        return lop;
    }

    public void setLop(String lop) {
        this.lop = lop;
    }

    public String getMaMH() {
        return maMH;
    }

    public void setMaMH(String maMH) {
        this.maMH = maMH;
    }

    public String getTenMH() {
        return tenMH;
    }

    public void setTenMH(String tenMH) {
        this.tenMH = tenMH;
    }

    public double getDiemLan1() {
        return diemLan1;
    }

    public void setDiemLan1(double diemLan1) {
        this.diemLan1 = diemLan1;
        tinhDiemVaXepLoai();
    }

    public double getDiemLan2() {
        return diemLan2;
    }

    public void setDiemLan2(double diemLan2) {
        this.diemLan2 = diemLan2;
        tinhDiemVaXepLoai();
    }

    public double getDiemCuoiKy() {
        return diemCuoiKy;
    }

    public void setDiemCuoiKy(double diemCuoiKy) {
        this.diemCuoiKy = diemCuoiKy;
        tinhDiemVaXepLoai();
    }

    public double getDiemTongKet() {
        return diemTongKet;
    }

    public void setDiemTongKet(double diemTongKet) {
        this.diemTongKet = diemTongKet;
    }

    public String getXepLoai() {
        return xepLoai;
    }

    public void setXepLoai(String xepLoai) {
        this.xepLoai = xepLoai;
    }
}