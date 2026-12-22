class SimpulGanda {
    Object nilai;
    SimpulGanda kanan;
    SimpulGanda kiri;

    SimpulGanda(Object nilai) {
        this.nilai = nilai;
    }
}

public class Double {
    SimpulGanda ujungDepan;

    void sisipDepan(Object nilaiBaru) {
        SimpulGanda baru = new SimpulGanda(nilaiBaru);
        if (ujungDepan != null) {
            baru.kanan = ujungDepan;
            ujungDepan.kiri = baru;
        }
        ujungDepan = baru;
    }

    void sisipSetelah(Object patokan, Object nilaiBaru) {
        SimpulGanda bantu = ujungDepan;
        while (bantu != null && !bantu.nilai.equals(patokan)) {
            bantu = bantu.kanan;
        }
        if (bantu == null) {
            System.out.println("Nilai " + patokan + " tidak ada.");
            return;
        }
        SimpulGanda baru = new SimpulGanda(nilaiBaru);
        baru.kanan = bantu.kanan;
        baru.kiri = bantu;
        if (bantu.kanan != null) {
            bantu.kanan.kiri = baru;
        }
        bantu.kanan = baru;
    }

    void sisipBelakang(Object nilaiBaru) {
        SimpulGanda baru = new SimpulGanda(nilaiBaru);
        if (ujungDepan == null) {
            ujungDepan = baru;
            return;
        }
        SimpulGanda bantu = ujungDepan;
        while (bantu.kanan != null) {
            bantu = bantu.kanan;
        }
        bantu.kanan = baru;
        baru.kiri = bantu;
    }

    void buangDepan() {
        if (ujungDepan == null) return;
        ujungDepan = ujungDepan.kanan;
        if (ujungDepan != null) {
            ujungDepan.kiri = null;
        }
    }

    void buangData(Object target) {
        if (ujungDepan == null) return;
        if (ujungDepan.nilai.equals(target)) {
            buangDepan();
            return;
        }
        SimpulGanda bantu = ujungDepan;
        while (bantu != null && !bantu.nilai.equals(target)) {
            bantu = bantu.kanan;
        }
        if (bantu == null) {
            System.out.println("Nilai " + target + " tidak ada.");
            return;
        }
        if (bantu.kanan != null) {
            bantu.kanan.kiri = bantu.kiri;
        }
        bantu.kiri.kanan = bantu.kanan;
    }

    void buangBelakang() {
        if (ujungDepan == null) return;
        if (ujungDepan.kanan == null) {
            ujungDepan = null;
            return;
        }
        SimpulGanda bantu = ujungDepan;
        while (bantu.kanan != null) {
            bantu = bantu.kanan;
        }
        bantu.kiri.kanan = null;
    }

    void cetakMaju() {
        SimpulGanda bantu = ujungDepan;
        while (bantu != null) {
            System.out.print(bantu.nilai + " <-> ");
            bantu = bantu.kanan;
        }
        System.out.println("null");
    }

    void cetakMundur() {
        if (ujungDepan == null) {
            System.out.println("null");
            return;
        }
        SimpulGanda bantu = ujungDepan;
        while (bantu.kanan != null) {
            bantu = bantu.kanan;
        }
        while (bantu != null) {
            System.out.print(bantu.nilai + " <-> ");
            bantu = bantu.kiri;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Double dl = new Double();

        dl.sisipDepan("Dua");
        dl.sisipDepan("Satu");
        dl.sisipBelakang("Empat");
        dl.sisipSetelah("Dua", "Tiga");

        System.out.print("Maju   : ");
        dl.cetakMaju();
        System.out.print("Mundur : ");
        dl.cetakMundur();

        dl.buangData("Tiga");
        dl.buangDepan();
        dl.buangBelakang();
        System.out.print("Akhir  : ");
        dl.cetakMaju();
    }
}
