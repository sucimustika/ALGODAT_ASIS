class Simpul {
    Object nilai;
    Simpul lanjut;

    Simpul(Object nilai) {
        this.nilai = nilai;
        this.lanjut = null;
    }
}

public class Single {
    Simpul awal;
    Simpul bantu;

    void sisipDepan(Object nilaiBaru) {
        Simpul baru = new Simpul(nilaiBaru);
        baru.lanjut = awal;
        awal = baru;
    }

    void sisipSetelah(Object patokan, Object nilaiBaru) {
        bantu = awal;
        while (bantu != null && !bantu.nilai.equals(patokan)) {
            bantu = bantu.lanjut;
        }
        if (bantu != null) {
            Simpul baru = new Simpul(nilaiBaru);
            baru.lanjut = bantu.lanjut;
            bantu.lanjut = baru;
        } else {
            System.out.println("Nilai " + patokan + " tidak ada.");
        }
    }

    void sisipBelakang(Object nilaiBaru) {
        Simpul baru = new Simpul(nilaiBaru);
        if (awal == null) {
            awal = baru;
            return;
        }
        bantu = awal;
        while (bantu.lanjut != null) {
            bantu = bantu.lanjut;
        }
        bantu.lanjut = baru;
    }

    void buangDepan() {
        if (awal != null) {
            awal = awal.lanjut;
        }
    }

    void buangData(Object target) {
        if (awal == null) return;
        if (awal.nilai.equals(target)) {
            buangDepan();
            return;
        }
        bantu = awal;
        while (bantu.lanjut != null && !bantu.lanjut.nilai.equals(target)) {
            bantu = bantu.lanjut;
        }
        if (bantu.lanjut != null) {
            bantu.lanjut = bantu.lanjut.lanjut;
        } else {
            System.out.println("Nilai " + target + " tidak ada.");
        }
    }

    void buangBelakang() {
        if (awal == null) return;
        if (awal.lanjut == null) {
            awal = null;
            return;
        }
        bantu = awal;
        while (bantu.lanjut.lanjut != null) {
            bantu = bantu.lanjut;
        }
        bantu.lanjut = null;
    }

    void cetak() {
        Simpul penunjuk = awal;
        while (penunjuk != null) {
            System.out.print(penunjuk.nilai + " -> ");
            penunjuk = penunjuk.lanjut;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Single list = new Single();

        list.sisipDepan("Q");
        list.sisipDepan("P");
        list.sisipBelakang("S");
        System.out.print("Awal & Akhir : ");
        list.cetak();

        list.sisipSetelah("Q", "R");
        System.out.print("Sisip Tengah : ");
        list.cetak();

        list.buangData("R");
        System.out.print("Hapus Tengah : ");
        list.cetak();

        list.buangDepan();
        list.buangBelakang();
        System.out.print("Sisa List    : ");
        list.cetak();
    }
}
