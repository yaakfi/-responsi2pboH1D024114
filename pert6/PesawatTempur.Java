package pert6;
class PesawatTempur extends KendaraanGalaksi {
    int jumlahRudal;

    PesawatTempur(String nama, int kapasitas, int rudal) {
        super(nama, kapasitas);
        this.jumlahRudal = rudal;
    }

    @Override
    void aktifkanMesin() {
        if (energi < 20) {
            System.out.println("Energi terlalu rendah! Pesawat tidak bisa diaktifkan.");
        } else {
            System.out.println("Mesin pesawat tempur diaktifkan.");
        }
    }

    @Override
    void jelajah(int km) {
        int kebutuhan = km * 3;

        if (energi < kebutuhan) {
            System.out.println("Energi tidak mencukupi untuk menjelajah sejauh " + km + " km.");
        } else {
            energi -= kebutuhan;
            System.out.println("Pesawat tempur menjelajah sejauh " + km + " km.");
        }
    }

    @Override
    void isiEnergi(int persen) {
        energi += persen;
        if (energi > 100) energi = 100;
    }

    void tembakRudal(int jumlah) {
        if (jumlah > jumlahRudal) {
            System.out.println("Rudal tidak mencukupi!");
        } else {
            jumlahRudal -= jumlah;
            System.out.println("Menembakkan " + jumlah + " rudal!");
        }
    }
}
