package model;

public class SinhVien {
    private String maSV;
    private String hoTen;
    private String gioiTinh;
    private String lop;
    private double diemTB;

    public SinhVien() {
}

public SinhVien(String maSV, String hoTen, String gioiTinh, String lop, double diemTB) {
    this.maSV = maSV;
    this.hoTen = hoTen;
    this.gioiTinh = gioiTinh;
    this.lop = lop;
    this.diemTB = diemTB;
}

    public String getMaSV() { return maSV; }
    public void setMaSV(String maSV) { this.maSV = maSV; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }

    public String getLop() { return lop; }
    public void setLop(String lop) { this.lop = lop; }

    public double getDiemTB() { return diemTB; }
    public void setDiemTB(double diemTB) { this.diemTB = diemTB; }
}