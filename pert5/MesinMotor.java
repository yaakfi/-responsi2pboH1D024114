package pert5;
class MesinMotor extends DefaultMesin {
    String tipeMotor;

    MesinMotor(String nama, int hp, String tipe) {
        super(nama, hp);
        this.tipeMotor = tipe;
    }

    @Override
    void tampilInfo() {
        System.out.println(
                "Mesin Motor " + namaMesin +
                        " | Tipe: " + tipeMotor +
                        " | Tenaga: " + hp + " HP"
        );
    }

    @Override
    double nilaiPerforma() {
        return hp * 1.2;
    }

    @Override
    String kategoriMesin() {
        return "Mesin Motor";
    }

    void suaraMesin() {
        System.out.println("Brummm! Mesin motor menyala!");
    }
}