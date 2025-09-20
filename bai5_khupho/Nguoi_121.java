package bai5_khupho;

public class Nguoi_121 {
    private String hoTen_121;
    private int namSinh_121;
    private String ngheNghiep_121;

    public Nguoi_121(String hoTen_121, int namSinh_121, String ngheNghiep_121) {
        this.hoTen_121 = hoTen_121;
        this.namSinh_121 = namSinh_121;
        this.ngheNghiep_121 = ngheNghiep_121;
    }

    // ✅ Getter cho namSinh
    public int getNamSinh_121() {
        return namSinh_121;
    }

    public String getHoTen_121() {
        return hoTen_121;
    }

    public String getNgheNghiep_121() {
        return ngheNghiep_121;
    }

    @Override
    public String toString() {
        return "Ho ten: " + hoTen_121 
             + ", Nam sinh: " + namSinh_121 
             + ", Nghe nghiep: " + ngheNghiep_121;
    }
}
