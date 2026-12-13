public class KiemTraDoTuoi {
    public String DoTuoi(int tuoi){
        if(tuoi < 18 || tuoi >60){
            throw new IllegalArgumentException("Tuoi khong hop le");
        } else {
            return  ("Tuoi hop le ");
        }
    }
}
