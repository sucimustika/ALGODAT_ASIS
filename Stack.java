public class Stack extends Single {

    public boolean kosong() {
        return awal == null;
    }

    public void dorong(Object nilaiBaru) {
        sisipDepan(nilaiBaru);
    }

    public Object tarik() {
        if (kosong()) {
            throw new IllegalStateException("Stack masih kosong!");
        }
        Object teratas = awal.nilai;
        buangDepan();
        return teratas;
    }

    public Object lihatAtas() {
        if (kosong()) {
            throw new IllegalStateException("Stack masih kosong!");
        }
        return awal.nilai;
    }

    public void bersihkan() {
        awal = null;
    }

    public static void main(String[] args) {
        Stack tumpukan = new Stack();

        tumpukan.dorong(100);
        tumpukan.dorong(200);
        tumpukan.dorong(300);
        System.out.print("Isi Stack  : ");
        tumpukan.cetak();

        System.out.println("Tarik      : " + tumpukan.tarik());
        System.out.println("Lihat Atas : " + tumpukan.lihatAtas());

        System.out.print("Sisa Stack : ");
        tumpukan.cetak();
    }
}
