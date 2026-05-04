class MobilOperasional extends Kendaraan {
    MobilOperasional(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    @Override
    void bergerak() {
        System.out.println(">>> Menuju lokasi pemeliharaan fasilitas.");
    }

    @Override
    void info() {
        System.out.println("JENIS: [MOBIL OPERASIONAL]");
        System.out.println("IDENTITAS: " + nama);
        System.out.println("DAYA TAMPUNG: " + kapasitas + " Staf/Logistik");
    }
}