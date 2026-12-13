import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraDoTuoiTest {
    //HL: 18,19,59,60
    //KHL: 17
    private KiemTraDoTuoi kiemTraDoTuoi;
    @BeforeEach
    public void Setup(){
        kiemTraDoTuoi = new KiemTraDoTuoi();
    }
    @Test
    public void HL_18(){
        String ThucTe = kiemTraDoTuoi.DoTuoi(18);
        String MongMuon = "Tuoi hop le ";
        assertEquals(ThucTe,MongMuon);
    }
    @Test
    public void HL_19(){
        String ThucTe = kiemTraDoTuoi.DoTuoi(18);
        String MongMuon = "Tuoi hop le ";
        assertEquals(ThucTe,MongMuon);
    }
    @Test
    public void HL_59(){
        String ThucTe = kiemTraDoTuoi.DoTuoi(18);
        String MongMuon = "Tuoi hop le ";
        assertEquals(ThucTe,MongMuon);
    }
    @Test
    public void HL_60(){
        String ThucTe = kiemTraDoTuoi.DoTuoi(18);
        String MongMuon = "Tuoi hop le ";
        assertEquals(ThucTe,MongMuon);
    }
    @Test
    public void KHL_17(){
        assertThrows(IllegalArgumentException.class, ()->{kiemTraDoTuoi.DoTuoi(17);});
    }
}