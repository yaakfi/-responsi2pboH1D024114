package pert5;
class DefaultMesin {
    String namaMesin;
    int hp;

    DefaultMesin(String nama, int hp) {
        this.namaMesin = nama;
        this.hp = hp;
    }

    void tampilInfo() {
        System.out.println("Mesin " + namaMesin + " | Tenaga: " + hp + " HP");
    }

    double nilaiPerforma() {
        return hp * 1.0;
    }

    String kategoriMesin() {
        return "Mesin Umum";
    }
}
