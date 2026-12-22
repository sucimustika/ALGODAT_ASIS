public class SearchRekursif {

    static int jumlahCek = 0;

    static int cariBiner(int[] larik, int kunci, int batasBawah, int batasAtas) {
        if (batasBawah > batasAtas) {
            return -1;
        }

        int tengah = batasBawah + (batasAtas - batasBawah) / 2;
        jumlahCek++;

        if (larik[tengah] == kunci) {
            return tengah;
        }
        if (kunci < larik[tengah]) {
            return cariBiner(larik, kunci, batasBawah, tengah - 1);
        }
        return cariBiner(larik, kunci, tengah + 1, batasAtas);
    }

    public static void main(String[] args) {
        int[] larik = {5, 14, 22, 31, 45, 59, 73, 88};
        int dicari = 59;

        jumlahCek = 0;
        int indeks = cariBiner(larik, dicari, 0, larik.length - 1);

        if (indeks != -1) {
            System.out.println("Angka " + dicari + " ada di indeks ke-" + indeks);
        } else {
            System.out.println("Angka " + dicari + " tidak ada di larik.");
        }
        System.out.println("Total pengecekan: " + jumlahCek);
    }
}
