class SimpulMelingkar {
    Object nilai;
    SimpulMelingkar lanjut;

    SimpulMelingkar(Object nilai) {
        this.nilai = nilai;
    }
}

public class Circular {
    SimpulMelingkar awal;

    void sisipDepan(Object nilaiBaru) {
        SimpulMelingkar baru = new SimpulMelingkar(nilaiBaru);
        if (awal == null) {
            awal = baru;
            baru.lanjut = awal;
            return;
        }
        SimpulMelingkar akhir = awal;
        while (akhir.lanjut != awal) {
            akhir = akhir.lanjut;
        }
        baru.lanjut = awal;
        akhir.lanjut = baru;
        awal = baru;
    }

    void sisipSetelah(Object patokan, Object nilaiBaru) {
        if (awal == null) {
            System.out.println("List masih kosong.");
            return;
        }
        SimpulMelingkar bantu = awal;
        do {
            if (bantu.nilai.equals(patokan)) {
                SimpulMelingkar baru = new SimpulMelingkar(nilaiBaru);
                baru.lanjut = bantu.lanjut;
                bantu.lanjut = baru;
                return;
            }
            bantu = bantu.lanjut;
        } while (bantu != awal);
        System.out.println("Nilai " + patokan + " tidak ada.");
    }

    void sisipBelakang(Object nilaiBaru) {
        SimpulMelingkar baru = new SimpulMelingkar(nilaiBaru);
        if (awal == null) {
            awal = baru;
            baru.lanjut = awal;
            return;
        }
        SimpulMelingkar akhir = awal;
        while (akhir.lanjut != awal) {
            akhir = akhir.lanjut;
        }
        akhir.lanjut = baru;
        baru.lanjut = awal;
    }

    void buangDepan() {
        if (awal == null) return;
        if (awal.lanjut == awal) {
            awal = null;
            return;
        }
        SimpulMelingkar akhir = awal;
        while (akhir.lanjut != awal) {
            akhir = akhir.lanjut;
        }
        awal = awal.lanjut;
        akhir.lanjut = awal;
    }

    void buangData(Object target) {
        if (awal == null) return;
        if (awal.nilai.equals(target)) {
            buangDepan();
            return;
        }
        SimpulMelingkar bantu = awal;
        while (bantu.lanjut != awal && !bantu.lanjut.nilai.equals(target)) {
            bantu = bantu.lanjut;
        }
        if (bantu.lanjut != awal) {
            bantu.lanjut = bantu.lanjut.lanjut;
        } else {
            System.out.println("Nilai " + target + " tidak ada.");
        }
    }

    void buangBelakang() {
        if (awal == null) return;
        if (awal.lanjut == awal) {
            awal = null;
            return;
        }
        SimpulMelingkar bantu = awal;
        while (bantu.lanjut.lanjut != awal) {
            bantu = bantu.lanjut;
        }
        bantu.lanjut = awal;
    }

    void cetak() {
        if (awal == null) {
            System.out.println("(kosong)");
            return;
        }
        SimpulMelingkar bantu = awal;
        do {
            System.out.print(bantu.nilai + " -> ");
            bantu = bantu.lanjut;
        } while (bantu != awal);
        System.out.println("(kembali ke " + awal.nilai + ")");
    }

    public static void main(String[] args) {
        Circular cl = new Circular();

        cl.sisipDepan("Selasa");
        cl.sisipDepan("Senin");
        cl.sisipBelakang("Kamis");
        cl.sisipSetelah("Selasa", "Rabu");
        System.out.print("Isi Circular : ");
        cl.cetak();

        cl.buangData("Rabu");
        cl.buangDepan();
        cl.buangBelakang();
        System.out.print("Setelah Hapus: ");
        cl.cetak();
    }
}
