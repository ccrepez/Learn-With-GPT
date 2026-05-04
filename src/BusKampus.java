class BusKampus extends Kendaraan {
    BusKampus(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    @Override
    void bergerak() {
        System.out.println(">>> Melalui rute koridor utama kampus.");
    }

    @Override
    void info() {
        System.out.println("JENIS: [BUS KAMPUS]");
        System.out.println("IDENTITAS: " + nama);
        System.out.println("DAYA TAMPUNG: " + kapasitas + " Penumpang");
    }
}