package pert5;
class MesinTraktor extends DefaultMesin {
    double kapasitasTarik;

    MesinTraktor(String nama, int hp, double tarik) {
        super(nama, hp);
        this.kapasitasTarik = tarik;
    }

    @Override
    void tampilInfo() {
        System.out.println(
                "Mesin Traktor " + namaMesin +
                        " | Tarik: " + kapasitasTarik + " ton" +
                        " | Tenaga: " + hp + " HP"
        );
    }

    @Override
    double nilaiPerforma() {
        return (hp * 0.9) + (kapasitasTarik * 10);
    }

    @Override
    String kategoriMesin() {
        return "Mesin Traktor";
    }

    void suaraMesin() {
        System.out.println("GGGRRRR! Hidup mesinnn!");
    }
}
