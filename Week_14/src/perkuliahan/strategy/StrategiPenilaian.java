package perkuliahan.strategy;

/**
 * STRATEGY PATTERN - Strategy (interface)
 *
 * Problem : Bobot penilaian berbeda per jenis mata kuliah. Jika ditulis
 *           dengan if-else, method perhitungan harus dibongkar setiap ada
 *           jenis mata kuliah baru.
 * Solution: Tiap aturan perhitungan dijadikan kelas sendiri yang
 *           mengimplementasikan interface ini.
 */
public interface StrategiPenilaian {

    String getNama();

    double hitungNilaiAkhir(KomponenNilai komponen);
}