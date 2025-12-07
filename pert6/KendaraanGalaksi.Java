package pert6;
abstract class KendaraanGalaksi {
    String nama;
    int energi;
    int kapasitas;

    KendaraanGalaksi(String nama, int kapasitas) {
        this.nama = nama;
        this.kapasitas = kapasitas;
        this.energi = 100;
    }

    void tampilStatus() {
        System.out.println(nama + " | Energi: " + energi + "% | Kapasitas: " + kapasitas + " orang");
    }

    abstract void aktifkanMesin();
    abstract void jelajah(int km);
    abstract void isiEnergi(int persen);
}
