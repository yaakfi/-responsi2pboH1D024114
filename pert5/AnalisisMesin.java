package pert5;
import java.util.Arrays;
import java.util.Comparator;

class AwnalisisMesin {
    public static void main(String[] args) {

        DefaultMesin[] data = new DefaultMesin[5];

        data[0] = new MesinMotor("Honda Supra X", 125, "Bebek");
        data[1] = new MesinTraktor("Kubota MX5200", 520, 5.0);
        data[2] = new MesinTraktorListrik("EcoTrac Z900", 300, 4.2, 70);
        data[3] = new MesinMotor("Yamaha R25", 250, "Sport");
        data[4] = new MesinTraktorListrik("Volta FarmX", 200, 3.5, 80);

        System.out.println("=== DATA MESIN MEGATECH ===");

        for (DefaultMesin m : data) {
            m.tampilInfo();
            System.out.println("Kategori: " + m.kategoriMesin());
            System.out.println("Performa: " + m.nilaiPerforma());
            System.out.println();
        }

        System.out.println("=== SUARA MESIN ===");
        for (DefaultMesin m : data) {
            if (m instanceof MesinMotor)
                ((MesinMotor) m).suaraMesin();
            else if (m instanceof MesinTraktorListrik)
                ((MesinTraktorListrik) m).suaraMesin();
            else if (m instanceof MesinTraktor)
                ((MesinTraktor) m).suaraMesin();
        }

        System.out.println("\n=== MESIN PERFORMA TERTINGGI ===");

        DefaultMesin terbaik = data[0];
        for (DefaultMesin m : data) {
            if (m.nilaiPerforma() > terbaik.nilaiPerforma()) {
                terbaik = m;
            }
        }
        System.out.println(terbaik.namaMesin + " → " + terbaik.nilaiPerforma());

        System.out.println("\n=== TOP 3 MESIN TERBAIK ===");

        Arrays.sort(data, Comparator.comparingDouble(DefaultMesin::nilaiPerforma).reversed());

        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + ". " +
                    data[i].namaMesin + " → " + data[i].nilaiPerforma());
        }
    }
}
