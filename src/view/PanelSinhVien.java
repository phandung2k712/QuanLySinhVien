package view;

import dao.SinhVienDAO;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import model.SinhVien;

public class PanelSinhVien extends JPanel {

    private final SinhVienDAO sinhVienDAO = new SinhVienDAO();

    private JTextField txtMaSV;
    private JTextField txtHoTen;
    private JTextField txtLop;
    private JTextField txtTimKiem;
    private JComboBox<String> cboGioiTinh;

    private JButton btnThem;
    private JButton btnSua;
    private JButton btnXoa;
    private JButton btnLamMoi;
    private JButton btnTimKiem;

    private JTable tblSinhVien;
    private DefaultTableModel tableModel;

    public PanelSinhVien() {
        initUI();
        attachEvents();
        loadData();
    }

    private void initUI() {
        setLayout(new BorderLayout(8, 8));

        JPanel pnTop = new JPanel(new BorderLayout(6, 6));

        JPanel pnForm = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 8, 5, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtMaSV = new JTextField(14);
        txtHoTen = new JTextField(18);
        txtLop = new JTextField(14);
        cboGioiTinh = new JComboBox<>(new String[]{"Nam", "Nữ"});

        gbc.gridx = 0; gbc.gridy = 0;
        pnForm.add(new JLabel("Mã SV:"), gbc);
        gbc.gridx = 1;
        pnForm.add(txtMaSV, gbc);

        gbc.gridx = 2; gbc.gridy = 0;
        pnForm.add(new JLabel("Họ tên:"), gbc);
        gbc.gridx = 3;
        pnForm.add(txtHoTen, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        pnForm.add(new JLabel("Lớp:"), gbc);
        gbc.gridx = 1;
        pnForm.add(txtLop, gbc);

        gbc.gridx = 2; gbc.gridy = 1;
        pnForm.add(new JLabel("Giới tính:"), gbc);
        gbc.gridx = 3;
        pnForm.add(cboGioiTinh, gbc);

        JPanel pnActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        btnThem = new JButton("Thêm");
        btnSua = new JButton("Sửa");
        btnXoa = new JButton("Xóa");
        btnLamMoi = new JButton("Làm mới");

        txtTimKiem = new JTextField(16);
        btnTimKiem = new JButton("Tìm kiếm");

        pnActions.add(btnThem);
        pnActions.add(btnSua);
        pnActions.add(btnXoa);
        pnActions.add(btnLamMoi);
        pnActions.add(new JLabel("   Tìm kiếm:"));
        pnActions.add(txtTimKiem);
        pnActions.add(btnTimKiem);

        pnTop.add(pnForm, BorderLayout.CENTER);
        pnTop.add(pnActions, BorderLayout.SOUTH);

        tableModel = new DefaultTableModel(
                new Object[]{"Mã SV", "Họ tên", "Lớp", "Giới tính"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblSinhVien = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tblSinhVien);

        add(pnTop, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    public void loadData() {
        try {
            loadTable(sinhVienDAO.getAllSinhVien());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không tải được danh sách sinh viên: " + ex.getMessage());
        }
    }

    private void loadTable(List<SinhVien> list) {
        tableModel.setRowCount(0);
        if (list == null) {
            return;
        }
        for (SinhVien sv : list) {
            tableModel.addRow(new Object[]{
                sv.getMaSV(),
                sv.getHoTen(),
                sv.getLop(),
                sv.getGioiTinh()
            });
        }
    }

    private void attachEvents() {
        btnThem.addActionListener(e -> xuLyThem());
        btnSua.addActionListener(e -> xuLySua());
        btnXoa.addActionListener(e -> xuLyXoa());
        btnLamMoi.addActionListener(e -> lamMoiForm());
        btnTimKiem.addActionListener(e -> xuLyTimKiem());

        tblSinhVien.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = tblSinhVien.getSelectedRow();
                if (row >= 0) {
                    txtMaSV.setText(valueAt(row, 0));
                    txtHoTen.setText(valueAt(row, 1));
                    txtLop.setText(valueAt(row, 2));
                    cboGioiTinh.setSelectedItem(valueAt(row, 3));
                    txtMaSV.setEditable(false);
                }
            }
        });
    }

    private String valueAt(int row, int col) {
        Object val = tableModel.getValueAt(row, col);
        return val != null ? val.toString() : "";
    }

    private SinhVien laySinhVienTuForm() {
        String maSV = txtMaSV.getText().trim();
        String hoTen = txtHoTen.getText().trim();
        String lop = txtLop.getText().trim();
        String gioiTinh = cboGioiTinh.getSelectedItem() != null ? cboGioiTinh.getSelectedItem().toString() : "Nam";

        if (maSV.isEmpty() || hoTen.isEmpty() || lop.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ Mã SV, Họ tên và Lớp!");
            return null;
        }

        SinhVien sv = new SinhVien();
        sv.setMaSV(maSV);
        sv.setHoTen(hoTen);
        sv.setLop(lop);
        sv.setGioiTinh(gioiTinh);
        return sv;
    }

    private void xuLyThem() {
        SinhVien sv = laySinhVienTuForm();
        if (sv == null) {
            return;
        }
        if (sinhVienDAO.insertSinhVien(sv)) {
            JOptionPane.showMessageDialog(this, "Thêm sinh viên thành công!");
            loadData();
            lamMoiForm();
        } else {
            JOptionPane.showMessageDialog(this, "Thêm sinh viên thất bại (có thể trùng Mã SV)!");
        }
    }

    private void xuLySua() {
        SinhVien sv = laySinhVienTuForm();
        if (sv == null) {
            return;
        }
        if (sinhVienDAO.updateSinhVien(sv)) {
            JOptionPane.showMessageDialog(this, "Cập nhật sinh viên thành công!");
            loadData();
            lamMoiForm();
        } else {
            JOptionPane.showMessageDialog(this, "Cập nhật sinh viên thất bại!");
        }
    }

    private void xuLyXoa() {
        String maSV = txtMaSV.getText().trim();
        if (maSV.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sinh viên cần xóa!");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Xóa sinh viên " + maSV + "?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm == JOptionPane.YES_OPTION) {
            if (sinhVienDAO.deleteSinhVien(maSV)) {
                JOptionPane.showMessageDialog(this, "Xóa sinh viên thành công!");
                loadData();
                lamMoiForm();
            } else {
                JOptionPane.showMessageDialog(this, "Xóa sinh viên thất bại!");
            }
        }
    }

    private void xuLyTimKiem() {
        String keyword = txtTimKiem.getText().trim();
        loadTable(sinhVienDAO.searchSinhVien(keyword));
    }

    private void lamMoiForm() {
        txtMaSV.setEditable(true);
        txtMaSV.setText("");
        txtHoTen.setText("");
        txtLop.setText("");
        txtTimKiem.setText("");
        if (cboGioiTinh.getItemCount() > 0) {
            cboGioiTinh.setSelectedIndex(0);
        }
        tblSinhVien.clearSelection();
    }
}