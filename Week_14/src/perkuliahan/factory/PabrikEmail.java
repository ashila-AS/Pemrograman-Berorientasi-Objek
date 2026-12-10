package perkuliahan.factory;

import perkuliahan.model.Mahasiswa;
import perkuliahan.observer.NotifikasiMahasiswa;
import perkuliahan.observer.PengamatKelas;

/**
 * FACTORY METHOD PATTERN - Concrete Creator
 * Membuat notifikasi email untuk mahasiswa.
 */
public class PabrikEmail extends PabrikNotifikasi {

    private final Mahasiswa mahasiswa;

    public PabrikEmail(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
    }

    @Override
    protected PengamatKelas buatNotifikasi() {
        return new NotifikasiMahasiswa(mahasiswa);
    }
}