package pert1;
class Pengguna {
    int umur;
    double berat;
    double tinggi;

    static final double FAKTOR_AKTIVITAS = 1.2;

    Pengguna(int umur, double berat, double tinggi) {
        this.umur = umur;
        this.berat = berat;
        this.tinggi = tinggi;
    }

    double hitungBMI() {
        double tinggiMeter = tinggi / 100.0;
        return berat / (tinggiMeter * tinggiMeter);
    }

    void tampilKategori() {
        double bmi = hitungBMI();
        if (bmi < 18.5) {
            System.out.println("Kategori: Kurus");
        } else if (bmi < 25) {
            System.out.println("Kategori: Normal");
        } else {
            System.out.println("Kategori: Obesitas");
        }
    }

    double hitungKalori() {
        return berat * FAKTOR_AKTIVITAS * 10;
    }

    void tampilInfo() {
        System.out.println("=== Informasi Kesehatan Pengguna ===");
        System.out.println("Umur: " + umur + " tahun");
        System.out.println("Berat: " + String.format("%.1f", berat) + " kg");
        System.out.println("Tinggi: " + String.format("%.1f", tinggi) + " cm");
        System.out.println("BMI: " + String.format("%.2f", hitungBMI()));

        tampilKategori();
        System.out.println("Kebutuhan Kalori: " + String.format("%.0f", hitungKalori()) + " kal/hari");
        System.out.println("====================================");
    }
}