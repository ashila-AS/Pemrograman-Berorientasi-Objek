package perkuliahan.observer;

/**
 * OBSERVER PATTERN - Concrete Observer (baru)
 *
 * Mengirim notifikasi (simulasi SMS) ke penerima.
 * Dibuat oleh PabrikSms (Factory Method).
 */
@SuppressWarnings("java:S106")
public class NotifikasiSms implements PengamatKelas {

    private final String namaPenerima;

    public NotifikasiSms(String namaPenerima) {
        this.namaPenerima = namaPenerima;
    }

    @Override
    public void update(String kodeKelas, String pesan) {
        System.out.println("  [SMS ke " + namaPenerima + "] " + kodeKelas + ": " + pesan);
    }
}