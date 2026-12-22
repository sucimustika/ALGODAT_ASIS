public class Queue extends Single {

    public boolean kosong() {
        return awal == null;
    }

    public void enqueue(Object nilaiBaru) {
        sisipBelakang(nilaiBaru);
    }

    public Object dequeue() {
        if (kosong()) {
            throw new IllegalStateException("Antrian masih kosong!");
        }
        Object palingDepan = awal.nilai;
        buangDepan();
        return palingDepan;
    }

    public Object depan() {
        if (kosong()) {
            throw new IllegalStateException("Antrian masih kosong!");
        }
        return awal.nilai;
    }

    public void bersihkan() {
        awal = null;
    }

    public static void main(String[] args) {
        Queue antrian = new Queue();

        antrian.enqueue("Andi");
        antrian.enqueue("Budi");
        antrian.enqueue("Cici");
        System.out.print("Antrian Awal : ");
        antrian.cetak();

        System.out.println("Keluar       : " + antrian.dequeue());
        System.out.println("Terdepan     : " + antrian.depan());

        System.out.print("Sisa Antrian : ");
        antrian.cetak();
    }
}
