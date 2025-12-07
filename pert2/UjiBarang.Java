package pert2;
class UjiBarang {
    public static void main(String[] args) {

        BarangMusik b1 = new BarangMusik("GTR-001", "Gitar Akustik Yamaha");
        b1.ubahHarga(1500000.0);
        b1.tambahStok(5);

        BarangMusik b2 = new BarangMusik("DRM-001", "Drum Set Pearl", 8500000.0, 3);

        System.out.println("=== INVENTARIS TOKO NADAKITA ===");
        b1.tampilInfo();
        b2.tampilInfo();
    }
}
