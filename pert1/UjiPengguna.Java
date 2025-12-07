package pert1;
class UjiPengguna {
    public static void main(String[] args) {

        Pengguna p = new Pengguna(25,60,170);

        p.tampilInfo();

        System.out.println();
        System.out.println("--- Demonstrasi Konstanta Final ---");
        System.out.println("Nilai faktor aktivitas: " + Pengguna.FAKTOR_AKTIVITAS);
        System.out.println("Faktor aktivitas bersifat final (konstan)");
        System.out.println("Artinya nilai ini tidak bisa diubah setelah diinisialisasi");
        System.out.println();
    }
}