package pert6;
public class UjiGalaksi {
    public static void main(String[] args) {
        System.out.println("=== UJI SISTEM KENDARAAN GALAKSI ===\n");

        // PESAWAT TEMPUR
        System.out.println("--- PESAWAT TEMPUR ---");
        PesawatTempur p = new PesawatTempur("Astra-Fury", 2, 8);

        p.aktifkanMesin();
        p.jelajah(10);
        p.jelajah(30);
        p.tembakRudal(3);
        p.tampilStatus();

        System.out.println();

        // KAPAL EKSPLORASI
        System.out.println("--- KAPAL EKSPLORASI ---");
        KapalEksplorasi k = new KapalEksplorasi("Voyager X", 10, 4);

        k.aktifkanMesin();
        k.jelajah(15);
        k.scanPlanet("Kepler-442b");
        k.tampilStatus();
    }
}

