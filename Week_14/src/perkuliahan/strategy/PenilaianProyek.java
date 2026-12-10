package perkuliahan.strategy;

/**
 * STRATEGY PATTERN - Concrete Strategy
 * Mata kuliah proyek: Tugas 70%, UTS 0%, UAS 30%.
 */
public class PenilaianProyek implements StrategiPenilaian {

    @Override
    public String getNama() {
        return "Proyek (70/0/30)";
    }

    @Override
    public double hitungNilaiAkhir(KomponenNilai k) {
        return (k.getTugas() * 0.70)
             + (k.getUas() * 0.30);
    }
}