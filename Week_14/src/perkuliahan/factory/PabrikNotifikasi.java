package perkuliahan.factory;

import perkuliahan.observer.KelasKuliah;
import perkuliahan.observer.PengamatKelas;

/**
 * FACTORY METHOD PATTERN - Creator (abstract)
 *
 * Problem : Pengamat notifikasi dibuat manual dengan new di Main, sehingga
 *           kode pemakai terikat ke kelas konkret dan harus diubah setiap
 *           ada jenis notifikasi baru.
 * Solution: Pembuatan objek diserahkan ke subclass lewat factory method
 *           buatNotifikasi(). Kode pemakai hanya mengenal PabrikNotifikasi.
 */
public abstract class PabrikNotifikasi {

    // Factory Method: dioverride oleh tiap pabrik konkret
    protected abstract PengamatKelas buatNotifikasi();

    // Memakai factory method untuk membuat pengamat lalu mendaftarkannya
    public PengamatKelas pasangKe(KelasKuliah kelas) {
        PengamatKelas pengamat = buatNotifikasi();
        kelas.attach(pengamat);
        return pengamat;
    }
}