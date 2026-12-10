package perkuliahan.factory;

import perkuliahan.observer.NotifikasiDosenWali;
import perkuliahan.observer.PengamatKelas;

/**
 * FACTORY METHOD PATTERN - Concrete Creator
 * Membuat notifikasi WhatsApp untuk dosen wali.
 */
public class PabrikWhatsApp extends PabrikNotifikasi {

    private final String namaDosen;

    public PabrikWhatsApp(String namaDosen) {
        this.namaDosen = namaDosen;
    }

    @Override
    protected PengamatKelas buatNotifikasi() {
        return new NotifikasiDosenWali(namaDosen);
    }
}