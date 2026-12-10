package perkuliahan.factory;

import perkuliahan.observer.NotifikasiSms;
import perkuliahan.observer.PengamatKelas;

/**
 * FACTORY METHOD PATTERN - Concrete Creator
 * Membuat notifikasi SMS (jenis notifikasi baru).
 */
public class PabrikSms extends PabrikNotifikasi {

    private final String namaPenerima;

    public PabrikSms(String namaPenerima) {
        this.namaPenerima = namaPenerima;
    }

    @Override
    protected PengamatKelas buatNotifikasi() {
        return new NotifikasiSms(namaPenerima);
    }
}