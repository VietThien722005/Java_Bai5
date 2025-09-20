package bai5_khupho;

import java.util.ArrayList;

public class HoDan_121 {
    private int soNha_121;
    private int soThanhVien_121;
    private ArrayList<Nguoi_121> thanhVien_121;

    // Constructor co 1 tham so
    public HoDan_121(int soNha_121) {
        this.soNha_121 = soNha_121;
        this.soThanhVien_121 = 0;
        this.thanhVien_121 = new ArrayList<>();
    }

    // ✅ Constructor co 2 tham so
    public HoDan_121(int soNha_121, int soThanhVien_121) {
        this.soNha_121 = soNha_121;
        this.soThanhVien_121 = soThanhVien_121;
        this.thanhVien_121 = new ArrayList<>();
    }

    public void themNguoi_121(Nguoi_121 nguoi_121) {
        thanhVien_121.add(nguoi_121);
    }

    public ArrayList<Nguoi_121> getThanhVien_121() {
        return thanhVien_121;
    }

    @Override
    public String toString() {
        StringBuilder sb_121 = new StringBuilder();
        sb_121.append("So nha: ").append(soNha_121)
              .append(", So thanh vien: ").append(soThanhVien_121).append("\n");
        for (Nguoi_121 nguoi_121 : thanhVien_121) {
            sb_121.append("   ").append(nguoi_121.toString()).append("\n");
        }
        return sb_121.toString();
    }
}
