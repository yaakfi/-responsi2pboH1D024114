package pert6;
class KapalEksplorasi extends KendaraanGalaksi {
    int modulScan;

    KapalEksplorasi(String nama, int kapasitas, int modulScan) {
        super(nama, kapasitas);
        this.modulScan = modulScan;
    }

    @Override
    void aktifkanMesin() {
        if (energi < 15) {
            System.out.println("Energi terlalu rendah! Kapal tidak bisa berangkat.");
        } else {
            System.out.println("Kapal eksplorasi siap berangkat!");
        }
    }

    @Override
    void jelajah(int km) {
        int kebutuhan = km * 2;

        if (energi < kebutuhan) {
            System.out.println("Energi tidak mencukupi untuk menjelajah sejauh " + km + " km.");
        } else {
            energi -= kebutuhan;
            System.out.println("Kapal eksplorasi menjelajah sejauh " + km + " km.");
        }
    }

    @Override
    void isiEnergi(int persen) {
        energi += persen;
        if (energi > 100) energi = 100;
    }

    void scanPlanet(String namaPlanet) {
        System.out.println("Melakukan scan pada planet " + namaPlanet + " dengan modul level " + modulScan + ".");
    }
}
