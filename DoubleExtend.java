class SimpulGandaTurunan extends Simpul {
    SimpulGandaTurunan kiri;

    SimpulGandaTurunan(Object nilai) {
        super(nilai);
        this.kiri = null;
    }
}

public class DoubleExtend extends Single {

    @Override
    void sisipDepan(Object nilaiBaru) {
        SimpulGandaTurunan baru = new SimpulGandaTurunan(nilaiBaru);
        if (awal != null) {
            baru.lanjut = awal;
            ((SimpulGandaTurunan) awal).kiri = baru;
        }
        awal = baru;
    }

    @Override
    void sisipBelakang(Object nilaiBaru) {
        if (awal == null) {
            sisipDepan(nilaiBaru);
            return;
        }
        SimpulGandaTurunan baru = new SimpulGandaTurunan(nilaiBaru);
        bantu = awal;
        while (bantu.lanjut != null) {
            bantu = bantu.lanjut;
        }
        bantu.lanjut = baru;
        baru.kiri = (SimpulGandaTurunan) bantu;
    }

    @Override
    void buangDepan() {
        super.buangDepan();
        if (awal != null) {
            ((SimpulGandaTurunan) awal).kiri = null;
        }
    }

    @Override
    void buangBelakang() {
        if (awal == null) return;
        if (awal.lanjut == null) {
            awal = null;
            return;
        }
        bantu = awal;
        while (bantu.lanjut != null) {
            bantu = bantu.lanjut;
        }
        ((SimpulGandaTurunan) bantu).kiri.lanjut = null;
    }

    void cetakMundur() {
        if (awal == null) {
            System.out.println("null");
            return;
        }
        SimpulGandaTurunan penunjuk = (SimpulGandaTurunan) awal;
        while (penunjuk.lanjut != null) {
            penunjuk = (SimpulGandaTurunan) penunjuk.lanjut;
        }
        while (penunjuk != null) {
            System.out.print(penunjuk.nilai + " <-> ");
            penunjuk = penunjuk.kiri;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        DoubleExtend list = new DoubleExtend();

        list.sisipDepan("Y");
        list.sisipDepan("X");
        list.sisipBelakang("Z");

        System.out.print("Maju   : ");
        list.cetak();

        System.out.print("Mundur : ");
        list.cetakMundur();

        list.buangDepan();
        list.buangBelakang();
        System.out.print("Sisa   : ");
        list.cetak();
    }
}
