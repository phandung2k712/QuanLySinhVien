
package view;
import dao.DiemDAO;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import model.Diem;
import model.MonHoc;

public class PanelDiem extends javax.swing.JPanel {

    public PanelDiem() {
        initComponents();
        ensureFallbackComponents();
        initCustomLogic();
        
    }
private final DiemDAO diemDAO = new DiemDAO();
    private final Map<String, String> monHocMap = new HashMap<>();
    private int selectedMaDiem = -1;

    private JComboBox<String> cboLocMon;
    private JComboBox<String> cboLocXepLoai;
    private JLabel lblTongKet;
    private JLabel lblXepLoai;

    private void ensureFallbackComponents() {
        if (cboLocMon == null) {
            cboLocMon = new JComboBox<>();
        }
        if (cboLocXepLoai == null) {
            cboLocXepLoai = new JComboBox<>();
        }
        if (lblTongKet == null) {
            lblTongKet = new JLabel("Tổng kết: --");
        }
        if (lblXepLoai == null) {
            lblXepLoai = new JLabel("Xếp loại: --");
        }
    }

    private void initCustomLogic() {
        cboLocXepLoai.removeAllItems();
        cboLocXepLoai.addItem("Tất cả");
        cboLocXepLoai.addItem("Giỏi");
        cboLocXepLoai.addItem("Khá");
        cboLocXepLoai.addItem("Trung bình");
        cboLocXepLoai.addItem("Yếu");

        loadData();
        attachEvents();
    }

    public void loadData() {
        loadComboBoxes();
        loadTableDiem(diemDAO.getAllDiem());
    }

    private void loadComboBoxes() {
        cboMonHoc.removeAllItems();
        cboLocMon.removeAllItems();
        monHocMap.clear();
        cboLocMon.addItem("ALL - Tất cả môn");

        for (MonHoc mh : diemDAO.getAllMonHoc()) {
            String label = mh.getMaMH() + " - " + mh.getTenMH();
            monHocMap.put(label, mh.getMaMH());
            cboMonHoc.addItem(label);
            cboLocMon.addItem(label);
        }
    }

    private String getSelectedMaMH() {
        Object selected = cboMonHoc.getSelectedItem();
        if (selected == null) {
            return null;
        }
        String key = selected.toString();
        if (monHocMap.containsKey(key)) {
            return monHocMap.get(key);
        }
        return key.split(" - ")[0].trim();
    }

    private void loadTableDiem(List<Diem> list) {
        DefaultTableModel model = new DefaultTableModel(
                new Object[]{
                    "Mã điểm", "Mã SV", "Họ tên", "Lớp", "Môn học",
                    "Lần 1", "Lần 2", "Cuối kỳ", "Tổng kết", "Xếp loại"
                },
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (Diem d : list) {
            model.addRow(new Object[]{
                d.getMaDiem(),
                d.getMaSV(),
                d.getHoTenSV(),
                d.getLop(),
                d.getMaMH() + " - " + d.getTenMH(),
                d.getDiemLan1(),
                d.getDiemLan2(),
                d.getDiemCuoiKy(),
                d.getDiemTongKet(),
                d.getXepLoai()
            });
        }
        tblDiem.setModel(model);
    }  
    
    

    
private void attachEvents() {
        DocumentListener previewListener = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                capNhatXemTruocDiem();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                capNhatXemTruocDiem();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                capNhatXemTruocDiem();
            }
        };

        txtLan1.getDocument().addDocumentListener(previewListener);
        txtLan2.getDocument().addDocumentListener(previewListener);
        txtCuoiKy.getDocument().addDocumentListener(previewListener);

        btnThem.addActionListener(e -> xuLyThem());
        btnSua.addActionListener(e -> xuLySua());
        btnXoa.addActionListener(e -> xuLyXoa());
        btnLamMoi.addActionListener(e -> lamMoiForm());
        btnTimKiem.addActionListener(e -> xuLyTimKiem());

        cboLocMon.addActionListener(e -> xuLyTimKiem());
        cboLocXepLoai.addActionListener(e -> xuLyTimKiem());

        tblDiem.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = tblDiem.getSelectedRow();
                if (row >= 0) {
                    selectedMaDiem = Integer.parseInt(tblDiem.getValueAt(row, 0).toString());
                    txtMaSV.setText(tblDiem.getValueAt(row, 1).toString());
                    txtHoten.setText(tblDiem.getValueAt(row, 2) != null ? tblDiem.getValueAt(row, 2).toString() : "");
                    txtLop.setText(tblDiem.getValueAt(row, 3) != null ? tblDiem.getValueAt(row, 3).toString() : "");
                    txtLan1.setText(tblDiem.getValueAt(row, 5).toString());
                    txtLan2.setText(tblDiem.getValueAt(row, 6).toString());
                    txtCuoiKy.setText(tblDiem.getValueAt(row, 7).toString());

                    String monHienThi = tblDiem.getValueAt(row, 4).toString();
                    String maMH = monHienThi.split(" - ")[0].trim();
                    for (int i = 0; i < cboMonHoc.getItemCount(); i++) {
                        String item = cboMonHoc.getItemAt(i);
                        if (item != null && item.startsWith(maMH + " -")) {
                            cboMonHoc.setSelectedIndex(i);
                            break;
                        }
                    }
                    capNhatXemTruocDiem();
                }
            }
        });
    }

    private void capNhatXemTruocDiem() {
        try {
            double l1 = Double.parseDouble(txtLan1.getText().trim());
            double l2 = Double.parseDouble(txtLan2.getText().trim());
            double ck = Double.parseDouble(txtCuoiKy.getText().trim());

            if (l1 < 0 || l1 > 10 || l2 < 0 || l2 > 10 || ck < 0 || ck > 10) {
                lblTongKet.setText("Tổng kết: --");
                lblXepLoai.setText("Xếp loại: --");
                return;
            }

            Diem temp = new Diem("SV", "MH", l1, l2, ck);
            lblTongKet.setText("Tổng kết: " + temp.getDiemTongKet());
            lblXepLoai.setText("Xếp loại: " + temp.getXepLoai());
        } catch (NumberFormatException ex) {
            lblTongKet.setText("Tổng kết: --");
            lblXepLoai.setText("Xếp loại: --");
        }
    }
    

    
private Diem layDiemTuForm(boolean requireMaDiem) throws NumberFormatException {
        String maSV = txtMaSV.getText().trim();
        String maMH = getSelectedMaMH();

        if (maSV.isEmpty() || maMH == null || maMH.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập Mã SV và chọn Môn học!");
            return null;
        }
        if (requireMaDiem && selectedMaDiem <= 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một dòng điểm trên bảng trước!");
            return null;
        }

        double l1 = Double.parseDouble(txtLan1.getText().trim());
        double l2 = Double.parseDouble(txtLan2.getText().trim());
        double ck = Double.parseDouble(txtCuoiKy.getText().trim());

        if (l1 < 0 || l1 > 10 || l2 < 0 || l2 > 10 || ck < 0 || ck > 10) {
            JOptionPane.showMessageDialog(this, "Điểm các lần phải nằm trong khoảng từ 0 đến 10!");
            return null;
        }

        Diem d = new Diem(maSV, maMH, l1, l2, ck);
        d.setMaDiem(selectedMaDiem);
        return d;
    }

    private void xuLyThem() {
        try {
            Diem d = layDiemTuForm(false);
            if (d == null) {
                return;
            }
            if (diemDAO.insertDiem(d)) {
                JOptionPane.showMessageDialog(this, "Thêm điểm thành công!");
                loadTableDiem(diemDAO.getAllDiem());
                lamMoiForm();
            } else {
                JOptionPane.showMessageDialog(this, "Không thêm được điểm (kiểm tra Mã SV tồn tại hoặc bị trùng môn học)!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số hợp lệ cho Điểm lần 1, Lần 2 và Cuối kỳ!");
        }
    }

    private void xuLySua() {
        try {
            Diem d = layDiemTuForm(true);
            if (d == null) {
                return;
            }
            if (diemDAO.updateDiem(d)) {
                JOptionPane.showMessageDialog(this, "Cập nhật điểm thành công!");
                loadTableDiem(diemDAO.getAllDiem());
                lamMoiForm();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật điểm thất bại!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số hợp lệ cho các cột điểm!");
        }
    }

    private void xuLyXoa() {
        if (selectedMaDiem <= 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn dòng điểm cần xóa!");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc muốn xóa bản ghi điểm này không?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm == JOptionPane.YES_OPTION) {
            if (diemDAO.deleteDiem(selectedMaDiem)) {
                JOptionPane.showMessageDialog(this, "Xóa điểm thành công!");
                loadTableDiem(diemDAO.getAllDiem());
                lamMoiForm();
            } else {
                JOptionPane.showMessageDialog(this, "Xóa điểm thất bại!");
            }
        }
    }

    private void xuLyTimKiem() {
        String keyword = txtTimKiem.getText().trim();
        String selectedMon = cboLocMon.getSelectedItem() != null ? cboLocMon.getSelectedItem().toString() : "ALL";
        String maMH = selectedMon.split(" - ")[0].trim();
        String xepLoai = cboLocXepLoai.getSelectedItem() != null ? cboLocXepLoai.getSelectedItem().toString() : "Tất cả";

        List<Diem> ketQua = diemDAO.searchDiem(keyword, maMH, xepLoai);
        loadTableDiem(ketQua);
    }

    private void lamMoiForm() {
        selectedMaDiem = -1;
        txtMaSV.setText("");
        txtHoten.setText("");
        txtLop.setText("");
        txtLan1.setText("");
        txtLan2.setText("");
        txtCuoiKy.setText("");
        txtTimKiem.setText("");
        if (cboMonHoc.getItemCount() > 0) {
            cboMonHoc.setSelectedIndex(0);
        }
        if (cboLocMon.getItemCount() > 0) {
            cboLocMon.setSelectedIndex(0);
        }
        if (cboLocXepLoai.getItemCount() > 0) {
            cboLocXepLoai.setSelectedIndex(0);
        }
        lblTongKet.setText("Tổng kết: --");
        lblXepLoai.setText("Xếp loại: --");
        tblDiem.clearSelection();
        loadTableDiem(diemDAO.getAllDiem());
    }
    
    

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        txtMaSV = new javax.swing.JTextField();
        txtLop = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        cboMonHoc = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtLan1 = new javax.swing.JTextField();
        txtLan2 = new javax.swing.JTextField();
        txtCuoiKy = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnTimKiem = new javax.swing.JButton();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDiem = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        txtHoten = new javax.swing.JTextField();

        setPreferredSize(new java.awt.Dimension(880, 520));

        jLabel1.setText("Mã SV");

        jLabel3.setText("Lớp");

        jLabel4.setText("Môn học");

        cboMonHoc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Java", "C++", "Python", "Thiết Kế Wed", "Đồ họa máy tính" }));

        jLabel5.setText("Điểm lần 1");

        jLabel6.setText("Điểm lần 2");

        jLabel7.setText("Điểm cuối kỳ");

        txtCuoiKy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCuoiKyActionPerformed(evt);
            }
        });

        jLabel8.setText("Tìm kiếm");

        txtTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimKiemActionPerformed(evt);
            }
        });

        btnTimKiem.setText("Tìm Kiếm");

        btnThem.setText("Thêm");

        btnSua.setText("Sửa");

        btnXoa.setText("Xóa");

        btnLamMoi.setText("Làm mới");

        tblDiem.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã Sv", "Họ Tên", "Môn học", "Điểm lần 1", "Điểm lần 2", "Điểm Cuối Kỳ", "Lớp", "Điểm Tổng kết", "Xếp loại"
            }
        ));
        jScrollPane1.setViewportView(tblDiem);

        jLabel2.setText("Họ tên");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtLop, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtMaSV, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cboMonHoc, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtHoten, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(88, 88, 88)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtLan1)
                            .addComponent(txtLan2)
                            .addComponent(txtCuoiKy)
                            .addComponent(txtTimKiem, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                        .addGap(31, 31, 31)
                        .addComponent(btnTimKiem))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnThem)
                        .addGap(18, 18, 18)
                        .addComponent(btnSua)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnXoa)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnLamMoi)))
                .addContainerGap(192, Short.MAX_VALUE))
            .addComponent(jScrollPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtMaSV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(txtLan1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtLan2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtLop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtCuoiKy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboMonHoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel8)
                        .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnTimKiem))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2)
                        .addComponent(txtHoten, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem)
                    .addComponent(btnSua)
                    .addComponent(btnXoa)
                    .addComponent(btnLamMoi))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(116, 116, 116))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtCuoiKyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCuoiKyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCuoiKyActionPerformed

    private void txtTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTimKiemActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JComboBox<String> cboMonHoc;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblDiem;
    private javax.swing.JTextField txtCuoiKy;
    private javax.swing.JTextField txtHoten;
    private javax.swing.JTextField txtLan1;
    private javax.swing.JTextField txtLan2;
    private javax.swing.JTextField txtLop;
    private javax.swing.JTextField txtMaSV;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
