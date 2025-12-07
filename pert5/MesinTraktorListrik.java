package pert5;
class MesinTraktorListrik extends MesinTraktor {
    double kapasitasBaterai;

    MesinTraktorListrik(String nama, int hp, double tarik, double baterai) {
        super(nama, hp, tarik);
        this.kapasitasBaterai = baterai;
    }

    @Override
    void tampilInfo() {
        System.out.println(
                "Mesin Traktor Listrik " + namaMesin +
                        " | Tarik: " + kapasitasTarik + " ton" +
                        " | Baterai: " + kapasitasBaterai + " kWh" +
                        " | Tenaga: " + hp + " HP"
        );
    }

    @Override
    double nilaiPerforma() {
        return (hp * 1.1) + (kapasitasBaterai * 5);
    }

    @Override
    String kategoriMesin() {
        return "Mesin Traktor Listrik";
    }

    @Override
    void suaraMesin() {
        System.out.println("Bzzzzz! Mesin traktor listrik aktif!");
    }
}
