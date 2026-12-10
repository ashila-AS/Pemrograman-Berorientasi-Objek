package perkuliahan.strategy;

/**
 * STRATEGY PATTERN - Concrete Strategy
 * Mata kuliah praktikum: Tugas 50%, UTS 20%, UAS 30%.
 */
public class PenilaianPraktikum implements StrategiPenilaian {

    @Override
    public String getNama() {
        return "Praktikum (50/20/30)";
    }

    @Override
    public double hitungNilaiAkhir(KomponenNilai k) {
        return (k.getTugas() * 0.50)
             + (k.getUts() * 0.20)
             + (k.getUas() * 0.30);
    }
}