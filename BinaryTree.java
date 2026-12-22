class SimpulPohon {
    int nilai;
    SimpulPohon anakKiri;
    SimpulPohon anakKanan;

    SimpulPohon(int nilai) {
        this.nilai = nilai;
    }
}

public class BinaryTree {
    private SimpulPohon akar;

    public void tambah(int nilai) {
        akar = sisip(akar, nilai);
    }

    private SimpulPohon sisip(SimpulPohon simpul, int nilai) {
        if (simpul == null) {
            return new SimpulPohon(nilai);
        }
        if (nilai < simpul.nilai) {
            simpul.anakKiri = sisip(simpul.anakKiri, nilai);
        } else {
            simpul.anakKanan = sisip(simpul.anakKanan, nilai);
        }
        return simpul;
    }

    public void preorder() {
        System.out.print("Pre-Order  : ");
        cetakPreorder(akar);
        System.out.println();
    }

    private void cetakPreorder(SimpulPohon simpul) {
        if (simpul == null) return;
        System.out.print(simpul.nilai + " ");
        cetakPreorder(simpul.anakKiri);
        cetakPreorder(simpul.anakKanan);
    }

    public void inorder() {
        System.out.print("In-Order   : ");
        cetakInorder(akar);
        System.out.println();
    }

    private void cetakInorder(SimpulPohon simpul) {
        if (simpul == null) return;
        cetakInorder(simpul.anakKiri);
        System.out.print(simpul.nilai + " ");
        cetakInorder(simpul.anakKanan);
    }

    public void postorder() {
        System.out.print("Post-Order : ");
        cetakPostorder(akar);
        System.out.println();
    }

    private void cetakPostorder(SimpulPohon simpul) {
        if (simpul == null) return;
        cetakPostorder(simpul.anakKiri);
        cetakPostorder(simpul.anakKanan);
        System.out.print(simpul.nilai + " ");
    }

    public int jumlahNode() {
        return hitungNode(akar);
    }

    private int hitungNode(SimpulPohon simpul) {
        if (simpul == null) return 0;
        return 1 + hitungNode(simpul.anakKiri) + hitungNode(simpul.anakKanan);
    }

    public int tinggiPohon() {
        return hitungTinggi(akar);
    }

    private int hitungTinggi(SimpulPohon simpul) {
        if (simpul == null) return 0;
        return 1 + Math.max(hitungTinggi(simpul.anakKiri), hitungTinggi(simpul.anakKanan));
    }

    public boolean apakahLengkap() {
        return cekLengkap(akar);
    }

    private boolean cekLengkap(SimpulPohon simpul) {
        if (simpul == null) return true;
        return cekLengkap(simpul.anakKiri)
            && cekLengkap(simpul.anakKanan)
            && hitungTinggi(simpul.anakKiri) == hitungTinggi(simpul.anakKanan);
    }

    public static void main(String[] args) {
        BinaryTree pohon = new BinaryTree();
        int[] daftar = {50, 30, 70, 20, 40, 60, 80};

        for (int angka : daftar) {
            pohon.tambah(angka);
        }

        pohon.preorder();
        pohon.inorder();
        pohon.postorder();

        System.out.println("\nJumlah Node  : " + pohon.jumlahNode());
        System.out.println("Tinggi Pohon : " + pohon.tinggiPohon());
        System.out.println("Complete?    : " + pohon.apakahLengkap());
    }
}
