public class GrafSimple {

    static class SimpulAdj {
        int tujuan;
        SimpulAdj lanjut;

        SimpulAdj(int tujuan) {
            this.tujuan = tujuan;
        }
    }

    static class AntrianBFS {
        int[] elemen;
        int depan = 0;
        int belakang = 0;

        AntrianBFS(int ukuran) {
            elemen = new int[ukuran];
        }

        void masuk(int v) {
            elemen[belakang++] = v;
        }

        int keluar() {
            return elemen[depan++];
        }

        boolean kosong() {
            return depan == belakang;
        }
    }

    int totalSimpul;
    SimpulAdj[] daftar;

    GrafSimple(int totalSimpul) {
        this.totalSimpul = totalSimpul;
        daftar = new SimpulAdj[totalSimpul];
    }

    private void sambung(int asal, int tujuan) {
        SimpulAdj baru = new SimpulAdj(tujuan);
        if (daftar[asal] == null) {
            daftar[asal] = baru;
            return;
        }
        SimpulAdj bantu = daftar[asal];
        while (bantu.lanjut != null) {
            bantu = bantu.lanjut;
        }
        bantu.lanjut = baru;
    }

    void tambahJalur(int a, int b) {
        sambung(a, b);
        sambung(b, a);
    }

    void cetakGraf() {
        System.out.println("Representasi Adjacency List:");
        for (int i = 0; i < totalSimpul; i++) {
            System.out.print("  [" + i + "] -> ");
            SimpulAdj bantu = daftar[i];
            while (bantu != null) {
                System.out.print(bantu.tujuan);
                if (bantu.lanjut != null) System.out.print(", ");
                bantu = bantu.lanjut;
            }
            System.out.println();
        }
    }

    void telusurBFS(int awal) {
        boolean[] dikunjungi = new boolean[totalSimpul];
        AntrianBFS antrian = new AntrianBFS(totalSimpul);

        dikunjungi[awal] = true;
        antrian.masuk(awal);

        System.out.print("Urutan BFS (" + awal + ") : ");
        while (!antrian.kosong()) {
            int aktif = antrian.keluar();
            System.out.print(aktif + " ");

            SimpulAdj bantu = daftar[aktif];
            while (bantu != null) {
                if (!dikunjungi[bantu.tujuan]) {
                    dikunjungi[bantu.tujuan] = true;
                    antrian.masuk(bantu.tujuan);
                }
                bantu = bantu.lanjut;
            }
        }
        System.out.println();
    }

    void telusurDFS(int awal) {
        boolean[] dikunjungi = new boolean[totalSimpul];
        System.out.print("Urutan DFS (" + awal + ") : ");
        prosesDFS(awal, dikunjungi);
        System.out.println();
    }

    private void prosesDFS(int aktif, boolean[] dikunjungi) {
        dikunjungi[aktif] = true;
        System.out.print(aktif + " ");

        SimpulAdj bantu = daftar[aktif];
        while (bantu != null) {
            if (!dikunjungi[bantu.tujuan]) {
                prosesDFS(bantu.tujuan, dikunjungi);
            }
            bantu = bantu.lanjut;
        }
    }

    public static void main(String[] args) {
        GrafSimple g = new GrafSimple(5);

        g.tambahJalur(0, 1);
        g.tambahJalur(0, 3);
        g.tambahJalur(1, 2);
        g.tambahJalur(2, 4);
        g.tambahJalur(3, 4);

        g.cetakGraf();
        g.telusurBFS(0);
        g.telusurDFS(0);
    }
}
