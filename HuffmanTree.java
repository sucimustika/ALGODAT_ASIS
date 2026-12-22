import java.util.PriorityQueue;

class SimpulHuffman implements Comparable<SimpulHuffman> {
    char karakter;
    int bobot;
    SimpulHuffman kiri;
    SimpulHuffman kanan;

    SimpulHuffman(char karakter, int bobot) {
        this.karakter = karakter;
        this.bobot = bobot;
    }

    SimpulHuffman(int bobot, SimpulHuffman kiri, SimpulHuffman kanan) {
        this.karakter = '*';
        this.bobot = bobot;
        this.kiri = kiri;
        this.kanan = kanan;
    }

    @Override
    public int compareTo(SimpulHuffman pembanding) {
        return Integer.compare(this.bobot, pembanding.bobot);
    }
}

public class HuffmanTree {

    static void cetakSandi(SimpulHuffman simpul, String sandi) {
        if (simpul == null) return;

        if (simpul.kiri == null && simpul.kanan == null) {
            System.out.println("  " + simpul.karakter + " (bobot " + simpul.bobot + ") => " + sandi);
            return;
        }

        cetakSandi(simpul.kiri, sandi + "0");
        cetakSandi(simpul.kanan, sandi + "1");
    }

    public static void main(String[] args) {
        char[] karakter = {'P', 'Q', 'R', 'S', 'T'};
        int[] bobot = {4, 7, 10, 15, 20};

        PriorityQueue<SimpulHuffman> pq = new PriorityQueue<>();
        for (int i = 0; i < karakter.length; i++) {
            pq.offer(new SimpulHuffman(karakter[i], bobot[i]));
        }

        while (pq.size() > 1) {
            SimpulHuffman cabangKiri = pq.poll();
            SimpulHuffman cabangKanan = pq.poll();
            SimpulHuffman induk = new SimpulHuffman(cabangKiri.bobot + cabangKanan.bobot, cabangKiri, cabangKanan);
            pq.offer(induk);
        }

        SimpulHuffman akar = pq.poll();
        System.out.println("Hasil Kode Huffman:");
        cetakSandi(akar, "");
    }
}
