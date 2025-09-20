package bai5_khupho;

import javax.swing.*;
import java.util.ArrayList;

public class KhuPho_121 {
    private ArrayList<HoDan_121> danhSachHoDan_121;

    public KhuPho_121() {
        danhSachHoDan_121 = new ArrayList<>();
    }

    public void nhapDuLieu_121() {
        int n_121 = Integer.parseInt(JOptionPane.showInputDialog("Nhap so ho dan: "));
        for (int i = 0; i < n_121; i++) {
            int soNha_121 = Integer.parseInt(JOptionPane.showInputDialog("Nhap so nha cua ho dan thu " + (i + 1) + ": "));
            int soThanhVien_121 = Integer.parseInt(JOptionPane.showInputDialog("Nhap so thanh vien trong ho: "));
            HoDan_121 hoDan_121 = new HoDan_121(soNha_121, soThanhVien_121);

            for (int j = 0; j < soThanhVien_121; j++) {
                String hoTen_121 = JOptionPane.showInputDialog("Nhap ho ten thanh vien thu " + (j + 1) + ": ");
                String ngaySinh_121 = JOptionPane.showInputDialog("Nhap ngay sinh (dd/MM/yyyy): ");
                String[] parts_121 = ngaySinh_121.split("/");
                int namSinh_121 = Integer.parseInt(parts_121[2]);
                String ngheNghiep_121 = JOptionPane.showInputDialog("Nhap nghe nghiep: ");

                Nguoi_121 nguoi_121 = new Nguoi_121(hoTen_121, namSinh_121, ngheNghiep_121);
                hoDan_121.themNguoi_121(nguoi_121);
            }

            danhSachHoDan_121.add(hoDan_121);
        }
    }

    // Hien thi ho dan co nguoi thuong tho (80 tuoi)
    public void hienThiThuongTho_121() {
        StringBuilder sb_121 = new StringBuilder("Danh sach ho dan co nguoi thuong tho (80 tuoi):\n");
        for (HoDan_121 hoDan_121 : danhSachHoDan_121) {
            for (Nguoi_121 nguoi_121 : hoDan_121.getThanhVien_121()) {
                int tuoi_121 = 2025 - nguoi_121.getNamSinh_121();
                if (tuoi_121 >= 80) {
                    sb_121.append(hoDan_121.toString()).append("\n");
                    break;
                }
            }
        }
        JOptionPane.showMessageDialog(null, sb_121.toString());
    }

    // ✅ Hien thi tat ca ho dan
    public void hienThiTatCaHoDan_121() {
        StringBuilder sb_121 = new StringBuilder("Danh sach tat ca ho dan:\n");
        for (HoDan_121 hoDan_121 : danhSachHoDan_121) {
            sb_121.append(hoDan_121.toString()).append("\n");
        }
        JOptionPane.showMessageDialog(null, sb_121.toString());
    }
}
