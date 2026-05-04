public class Main {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   UC CAMPUS TRANSPORTATION MONITORING    ");
        System.out.println("==========================================\n");

        Kendaraan[] daftarKendaraan = new Kendaraan[4];

        daftarKendaraan[0] = new BusKampus("Shuttle UC-01", 40);
        daftarKendaraan[1] = new MobilOperasional("Maintenance Van", 6);
        daftarKendaraan[2] = new SepedaListrik("E-Ride Green", 1);

        daftarKendaraan[3] = new Kendaraan("Buggy Car VIP", 4) {
            @Override
            void bergerak() {
                System.out.println(">>> Mengantar tamu khusus ke Gedung Rektorat.");
            }

            @Override
            void info() {
                System.out.println("JENIS: [KENDARAAN KHUSUS - ANONYMOUS]");
                System.out.println("IDENTITAS: " + nama);
                System.out.println("DAYA TAMPUNG: " + kapasitas + " Orang");
            }
        };

        for (Kendaraan k : daftarKendaraan) {
            k.info();
            k.bergerak();
            System.out.println("------------------------------------------");
        }

        System.out.println("Status: Semua sistem transportasi terpantau aktif.");
    }
}