package perkuliahan.strategy;

/**
 * STRATEGY PATTERN - Concrete Strategy
 * Mata kuliah teori: Tugas 30%, UTS 30%, UAS 40%.
 */
public class PenilaianTeori implements StrategiPenilaian {

    @Override
    public String getNama() {
        return "Teori (30/30/40)";
    }

    @Override
    public double hitungNilaiAkhir(KomponenNilai k) {
        return (k.getTugas() * 0.30)
             + (k.getUts() * 0.30)
             + (k.getUas() * 0.40);
    }
}