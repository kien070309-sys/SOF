import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVien> dsSinhVien = new ArrayList<>();
    // Cac truong khong duoc de trong
    public boolean themSV(SinhVien sv){
        if(sv == null){
            throw new IllegalArgumentException("Cac truong khong duoc de trong");
        }
        // validate trong:
        if(sv.getMaSV() == null || sv.getMaSV().trim().isEmpty() ||
        sv.getTenSV() == null || sv.getTenSV().trim().isEmpty() ||
        sv.getChuyenNganh() == null || sv.getChuyenNganh().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc de trong");
        }
        // validate DiemTB:
        if(sv.getDiemTrungBinh() <0 || sv.getDiemTrungBinh() > 10){
            throw new IllegalArgumentException("Diem trung binh phai trong khoang 0-10");
        }
        return true;
    }
    //
    public boolean Themsv(SinhVien sp){
        dsSinhVien.add(sp);
        return true;
    }
}
