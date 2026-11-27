package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Diem;
import model.MonHoc;

public class DiemDAO {

    private static final String BASE_SELECT =
            "SELECT d.MaDiem, d.MaSV, sv.HoTen, sv.Lop, d.MaMH, mh.TenMH, " +
            "d.DiemLan1, d.DiemLan2, d.DiemCuoiKy, d.DiemTongKet, d.XepLoai " +
            "FROM Diem d " +
            "JOIN SinhVien sv ON d.MaSV = sv.MaSV " +
            "JOIN MonHoc mh ON d.MaMH = mh.MaMH ";

    private Diem mapResultSet(ResultSet rs) throws SQLException {
        Diem d = new Diem();
        d.setMaDiem(rs.getInt("MaDiem"));
        d.setMaSV(rs.getString("MaSV"));
        d.setHoTenSV(rs.getString("HoTen"));
        d.setLop(rs.getString("Lop"));
        d.setMaMH(rs.getString("MaMH"));
        d.setTenMH(rs.getString("TenMH"));
        d.setDiemLan1(rs.getDouble("DiemLan1"));
        d.setDiemLan2(rs.getDouble("DiemLan2"));
        d.setDiemCuoiKy(rs.getDouble("DiemCuoiKy"));
        d.setDiemTongKet(rs.getDouble("DiemTongKet"));
        d.setXepLoai(rs.getString("XepLoai"));
        return d;
    }

    public List<MonHoc> getAllMonHoc() {
        List<MonHoc> list = new ArrayList<>();
        String sql = "SELECT MaMH, TenMH, SoTinChi FROM MonHoc ORDER BY MaMH";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new MonHoc(
                        rs.getString("MaMH"),
                        rs.getString("TenMH"),
                        rs.getInt("SoTinChi")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Diem> getAllDiem() {
        List<Diem> list = new ArrayList<>();
        String sql = BASE_SELECT + "ORDER BY d.MaSV, d.MaMH";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insertDiem(Diem d) {
        String sql = "INSERT INTO Diem (MaSV, MaMH, DiemLan1, DiemLan2, DiemCuoiKy) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, d.getMaSV());
            ps.setString(2, d.getMaMH());
            ps.setDouble(3, d.getDiemLan1());
            ps.setDouble(4, d.getDiemLan2());
            ps.setDouble(5, d.getDiemCuoiKy());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateDiem(Diem d) {
        String sql = "UPDATE Diem SET DiemLan1 = ?, DiemLan2 = ?, DiemCuoiKy = ? WHERE MaDiem = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, d.getDiemLan1());
            ps.setDouble(2, d.getDiemLan2());
            ps.setDouble(3, d.getDiemCuoiKy());
            ps.setInt(4, d.getMaDiem());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteDiem(int maDiem) {
        String sql = "DELETE FROM Diem WHERE MaDiem = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maDiem);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Diem> searchDiem(String keyword, String maMH, String xepLoai) {
        List<Diem> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder(BASE_SELECT + "WHERE 1=1 ");
        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append("AND (d.MaSV LIKE ? OR sv.HoTen LIKE ?) ");
            String kw = "%" + keyword.trim() + "%";
            params.add(kw);
            params.add(kw);
        }

        if (maMH != null && !maMH.isEmpty() && !"ALL".equals(maMH)) {
            sql.append("AND d.MaMH = ? ");
            params.add(maMH);
        }

        if (xepLoai != null && !xepLoai.isEmpty() && !"Tất cả".equals(xepLoai)) {
            sql.append("AND d.XepLoai = ? ");
            params.add(xepLoai);
        }

        sql.append("ORDER BY d.MaSV, d.MaMH");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSet(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}