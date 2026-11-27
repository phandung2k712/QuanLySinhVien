package view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class MainFrame extends javax.swing.JFrame {

    private CardLayout cardLayout;
    private JPanel pnContent;
    private JPanel panelTrangChu;
    private PanelDiem panelDiem;
    private PanelSinhVien panelSinhVien;
    
    
    public MainFrame() {
    setTitle("Phần Mềm Quản Lý Điểm Sinh Viên");
    setSize(920, 620);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

    initMainUI();
    initNavigation();
}

    private void initMainUI() {
        JPanel pnTop = new JPanel(new BorderLayout());
        JPanel pnLeftMenu = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 8));
        JPanel pnRightMenu = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 8));

        btnTrangChu = new JButton("Trang chủ");
        btnQLSinhVien = new JButton("Quản lý sinh viên");
        btnQLDiem = new JButton("Quản lý điểm");
        btnDangXuat = new JButton("Đăng xuất");
        btnThoat = new JButton("Thoát");

        pnLeftMenu.add(btnTrangChu);
        pnLeftMenu.add(btnQLSinhVien);
        pnLeftMenu.add(btnQLDiem);

        pnRightMenu.add(btnDangXuat);
        pnRightMenu.add(btnThoat);

        pnTop.add(pnLeftMenu, BorderLayout.WEST);
        pnTop.add(pnRightMenu, BorderLayout.EAST);

        cardLayout = new CardLayout();
        pnContent = new JPanel(cardLayout);

        panelTrangChu = new JPanel(new BorderLayout());
        JLabel lblWelcome = new JLabel("HỆ THỐNG QUẢN LÝ ĐIỂM SINH VIÊN", JLabel.CENTER);
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 22));
        panelTrangChu.add(lblWelcome, BorderLayout.CENTER);

        panelDiem = new PanelDiem();
        panelSinhVien = new PanelSinhVien();

        pnContent.add(panelTrangChu, "TRANG_CHU");
        pnContent.add(panelSinhVien, "SINH_VIEN");
        pnContent.add(panelDiem, "DIEM");
        

        pnContent.add(panelTrangChu, "TRANG_CHU");
        pnContent.add(panelDiem, "DIEM");

        setLayout(new BorderLayout());
        add(pnTop, BorderLayout.NORTH);
        add(pnContent, BorderLayout.CENTER);
    }

    private void initNavigation() {
        cardLayout.show(pnContent, "TRANG_CHU");

        btnTrangChu.addActionListener(e -> cardLayout.show(pnContent, "TRANG_CHU"));

        btnQLSinhVien.addActionListener(e ->{
                
                panelSinhVien.loadData();
                cardLayout.show(pnContent, "SINH_VIEN");
        });

        btnQLDiem.addActionListener(e -> {
            panelDiem.loadData();
            cardLayout.show(pnContent, "DIEM");
        });

        btnDangXuat.addActionListener(e -> {
            int chon = JOptionPane.showConfirmDialog(
                    this,
                    "Bạn có muốn đăng xuất không?",
                    "Xác nhận",
                    JOptionPane.YES_NO_OPTION
            );
            if (chon == JOptionPane.YES_OPTION) {
                this.dispose();
                new LoginFrame().setVisible(true);
            }
        });

        btnThoat.addActionListener(e -> System.exit(0));
    }

    public static void main(String args[]) {
    java.awt.EventQueue.invokeLater(() -> new MainFrame().setVisible(true));
   }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnTrangChu = new javax.swing.JButton();
        btnQLSinhVien = new javax.swing.JButton();
        btnQLDiem = new javax.swing.JButton();
        btnDangXuat = new javax.swing.JButton();
        btnThoat = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(920, 620));

        btnTrangChu.setText("Trang chủ");

        btnQLSinhVien.setText("QLy Sinh viên");
        btnQLSinhVien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQLSinhVienActionPerformed(evt);
            }
        });

        btnQLDiem.setText("Qly Điểm");

        btnDangXuat.setText("Đăng xuất");

        btnThoat.setText("Thoát");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(btnTrangChu)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnQLSinhVien)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnQLDiem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnDangXuat)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnThoat)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTrangChu)
                    .addComponent(btnQLSinhVien)
                    .addComponent(btnQLDiem)
                    .addComponent(btnDangXuat)
                    .addComponent(btnThoat))
                .addGap(0, 277, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnQLSinhVienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQLSinhVienActionPerformed
        
    }//GEN-LAST:event_btnQLSinhVienActionPerformed

    
  
       

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDangXuat;
    private javax.swing.JButton btnQLDiem;
    private javax.swing.JButton btnQLSinhVien;
    private javax.swing.JButton btnThoat;
    private javax.swing.JButton btnTrangChu;
    // End of variables declaration//GEN-END:variables
}
