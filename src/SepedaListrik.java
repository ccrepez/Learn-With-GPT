class SepedaListrik extends Kendaraan {
    SepedaListrik(String nama, int kapasitas) {
        super(nama, kapasitas);
    }

    @Override
    void bergerak() {
        System.out.println(">>> Melintasi jalur pedestrian ramah lingkungan.");
    }

    @Override
    void info() {
        System.out.println("JENIS: [SEPEDA LISTRIK]");
        System.out.println("IDENTITAS: " + nama);
        System.out.println("DAYA TAMPUNG: " + kapasitas + " Orang");
    }
}