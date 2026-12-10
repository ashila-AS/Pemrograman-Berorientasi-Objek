package perkuliahan.strategy;

/**
 * STRATEGY PATTERN - Context
 *
 * Menyimpan strategi yang sedang dipakai dan menjalankannya.
 * Strategi dapat diganti saat program berjalan lewat setStrategi().
 */
public class PenghitungNilaiAkhir {

    private StrategiPenilaian strategi;

    public PenghitungNilaiAkhir(StrategiPenilaian strategi) {
        this.strategi = strategi;
    }

    public void setStrategi(StrategiPenilaian strategi) {
        this.strategi = strategi;
    }

    public String getNamaStrategi() {
        return strategi.getNama();
    }

    public double hitung(KomponenNilai komponen) {
        return strategi.hitungNilaiAkhir(komponen);
    }

    // Skala sama dengan NilaiLamaAdapter
    public String konversiHuruf(double nilai) {
        if (nilai >= 85) return "A";
        if (nilai >= 75) return "B";
        if (nilai >= 60) return "C";
        if (nilai >= 50) return "D";
        return "E";
    }
}