package perkuliahan;

import java.util.List;

import perkuliahan.adapter.LayananNilai;
import perkuliahan.adapter.NilaiLamaAdapter;
import perkuliahan.adapter.SistemNilaiLama;
import perkuliahan.factory.PabrikEmail;
import perkuliahan.factory.PabrikNotifikasi;
import perkuliahan.factory.PabrikSms;
import perkuliahan.factory.PabrikWhatsApp;
import perkuliahan.model.Mahasiswa;
import perkuliahan.model.MataKuliah;
import perkuliahan.observer.KelasKuliah;
import perkuliahan.observer.LogAkademik;
import perkuliahan.observer.NotifikasiDosenWali;
import perkuliahan.observer.NotifikasiMahasiswa;
import perkuliahan.singleton.DatabaseAkademik;
import perkuliahan.strategy.KomponenNilai;
import perkuliahan.strategy.PenghitungNilaiAkhir;
import perkuliahan.strategy.PenilaianPraktikum;
import perkuliahan.strategy.PenilaianProyek;
import perkuliahan.strategy.PenilaianTeori;

/**
 * Titik masuk program: simulasi alur Sistem Informasi Perkuliahan
 * yang menerapkan Singleton, Adapter, Observer, Strategy, dan Factory Method.
 */
@SuppressWarnings({"java:S106", "java:S1172"})
public class Main {

    private static final String NIM_ANDI = "2201001";
    private static final String NIM_SITI = "2201002";

    public static void main(String[] args) {

        // ===== 1. SINGLETON =====
        System.out.println("=== 1. SINGLETON: DatabaseAkademik ===");
        DatabaseAkademik db1 = DatabaseAkademik.getInstance();
        DatabaseAkademik db2 = DatabaseAkademik.getInstance();   // tidak membuat objek baru
        System.out.println("db1 == db2 ? " + (db1 == db2));

        db1.tambahMahasiswa(new Mahasiswa(NIM_ANDI, "Andi"));
        db1.tambahMahasiswa(new Mahasiswa(NIM_SITI, "Siti"));
        db1.tambahMataKuliah(new MataKuliah("IF201", "Pemrograman Berorientasi Objek", 3));
        db1.tambahMataKuliah(new MataKuliah("IF202", "Basis Data", 3));
        System.out.println("Dibaca dari db2: " + db2.getMahasiswa(NIM_SITI).getNama());

        // ===== 2. ADAPTER =====
        System.out.println("\n=== 2. ADAPTER: Sistem Nilai Lama -> KHS ===");
        LayananNilai layananNilai = new NilaiLamaAdapter(new SistemNilaiLama());

        for (String nim : List.of(NIM_ANDI, NIM_SITI)) {
            Mahasiswa m = db1.getMahasiswa(nim);
            double totalMutu = 0;
            int totalSks = 0;
            System.out.println("KHS " + m.getNama() + " (" + nim + ")");

            for (String kode : List.of("IF201", "IF202")) {
                MataKuliah mk = db1.getMataKuliah(kode);
                String huruf = layananNilai.getNilaiHuruf(nim, kode);
                double bobot = layananNilai.getBobot(nim, kode);
                totalMutu += bobot * mk.getSks();
                totalSks += mk.getSks();
                System.out.printf("  %-32s %d SKS  %s (%.1f)%n", mk.getNama(), mk.getSks(), huruf, bobot);
            }
            System.out.printf("  IPS = %.2f%n", totalMutu / totalSks);
        }

        // ===== 3. OBSERVER =====
        System.out.println("\n=== 3. OBSERVER: Notifikasi Kelas ===");
        KelasKuliah kelasPBO = new KelasKuliah("IF201-A", "Senin 08:00");
        NotifikasiMahasiswa andi = new NotifikasiMahasiswa(db1.getMahasiswa(NIM_ANDI));
        NotifikasiMahasiswa siti = new NotifikasiMahasiswa(db1.getMahasiswa(NIM_SITI));

        kelasPBO.attach(andi);
        kelasPBO.attach(siti);
        kelasPBO.attach(new NotifikasiDosenWali("Dr. Budi"));
        kelasPBO.attach(new LogAkademik());

        System.out.println("> Dosen mengubah jadwal:");
        kelasPBO.ubahJadwal("Rabu 13:00");

        System.out.println("> Siti mengundurkan diri (detach), lalu nilai diumumkan:");
        kelasPBO.detach(siti);
        kelasPBO.umumkanNilai();

        // ===== 4. STRATEGY =====
        System.out.println("\n=== 4. STRATEGY: Nilai Akhir per Jenis Mata Kuliah ===");
        KomponenNilai komponen = new KomponenNilai(90, 60, 80);
        System.out.println("Komponen -> Tugas: 90, UTS: 60, UAS: 80");

        PenghitungNilaiAkhir penghitung = new PenghitungNilaiAkhir(new PenilaianTeori());
        cetakNilaiAkhir(penghitung, komponen);

        penghitung.setStrategi(new PenilaianPraktikum());   // strategi diganti saat runtime
        cetakNilaiAkhir(penghitung, komponen);

        penghitung.setStrategi(new PenilaianProyek());
        cetakNilaiAkhir(penghitung, komponen);

        // ===== 5. FACTORY METHOD =====
        System.out.println("\n=== 5. FACTORY METHOD: Pembuatan Notifikasi ===");
        KelasKuliah kelasBD = new KelasKuliah("IF202-A", "Selasa 10:00");

        List<PabrikNotifikasi> daftarPabrik = List.of(
                new PabrikEmail(db1.getMahasiswa(NIM_ANDI)),
                new PabrikWhatsApp("Dr. Budi"),
                new PabrikSms("Siti"));

        for (PabrikNotifikasi pabrik : daftarPabrik) {
            pabrik.pasangKe(kelasBD);   // objek dibuat lewat factory method
        }

        System.out.println("> Dosen mengubah jadwal:");
        kelasBD.ubahJadwal("Kamis 09:00");
    }

    private static void cetakNilaiAkhir(PenghitungNilaiAkhir penghitung, KomponenNilai komponen) {
        double akhir = penghitung.hitung(komponen);
        System.out.printf("  %-22s -> %.1f (%s)%n",
                penghitung.getNamaStrategi(), akhir, penghitung.konversiHuruf(akhir));
    }
}