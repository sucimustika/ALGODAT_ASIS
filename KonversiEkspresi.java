public class KonversiEkspresi {

    private boolean cekAngkaHuruf(char c) {
        return Character.isLetterOrDigit(c);
    }

    private int levelOp(char op) {
        switch (op) {
            case '^': return 3;
            case '*':
            case '/': return 2;
            case '+':
            case '-': return 1;
            default: return 0;
        }
    }

    private int hitungPangkat(int basis, int pangkat) {
        int hasil = 1;
        for (int i = 0; i < pangkat; i++) {
            hasil *= basis;
        }
        return hasil;
    }

    public String kePostfix(String infix) {
        Stack st = new Stack();
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);
            if (c == ' ') continue;

            if (cekAngkaHuruf(c)) {
                out.append(c).append(' ');
            } else if (c == '(') {
                st.dorong(c);
            } else if (c == ')') {
                while (!st.kosong() && (char) st.lihatAtas() != '(') {
                    out.append((char) st.tarik()).append(' ');
                }
                if (!st.kosong()) st.tarik();
            } else {
                while (!st.kosong() && (char) st.lihatAtas() != '('
                        && (levelOp((char) st.lihatAtas()) > levelOp(c)
                        || (levelOp((char) st.lihatAtas()) == levelOp(c) && c != '^'))) {
                    out.append((char) st.tarik()).append(' ');
                }
                st.dorong(c);
            }
        }

        while (!st.kosong()) {
            out.append((char) st.tarik()).append(' ');
        }
        return out.toString().trim();
    }

    public String kePrefix(String infix) {
        StringBuilder dibalik = new StringBuilder();
        for (int i = infix.length() - 1; i >= 0; i--) {
            char c = infix.charAt(i);
            if (c == '(') dibalik.append(')');
            else if (c == ')') dibalik.append('(');
            else dibalik.append(c);
        }

        Stack st = new Stack();
        StringBuilder sementara = new StringBuilder();
        for (int i = 0; i < dibalik.length(); i++) {
            char c = dibalik.charAt(i);
            if (c == ' ') continue;

            if (cekAngkaHuruf(c)) {
                sementara.append(c);
            } else if (c == '(') {
                st.dorong(c);
            } else if (c == ')') {
                while (!st.kosong() && (char) st.lihatAtas() != '(') {
                    sementara.append((char) st.tarik());
                }
                if (!st.kosong()) st.tarik();
            } else {
                while (!st.kosong() && (char) st.lihatAtas() != '('
                        && (levelOp((char) st.lihatAtas()) > levelOp(c)
                        || (levelOp((char) st.lihatAtas()) == levelOp(c) && c == '^'))) {
                    sementara.append((char) st.tarik());
                }
                st.dorong(c);
            }
        }

        while (!st.kosong()) {
            sementara.append((char) st.tarik());
        }

        StringBuilder prefix = new StringBuilder();
        for (int i = sementara.length() - 1; i >= 0; i--) {
            prefix.append(sementara.charAt(i)).append(' ');
        }
        return prefix.toString().trim();
    }

    public int hitungPostfix(String postfix) {
        Stack st = new Stack();
        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);
            if (c == ' ') continue;

            if (c >= '0' && c <= '9') {
                st.dorong(c - '0');
            } else {
                int kanan = (int) st.tarik();
                int kiri = (int) st.tarik();
                if (c == '+') st.dorong(kiri + kanan);
                else if (c == '-') st.dorong(kiri - kanan);
                else if (c == '*') st.dorong(kiri * kanan);
                else if (c == '/') st.dorong(kiri / kanan);
                else if (c == '^') st.dorong(hitungPangkat(kiri, kanan));
            }
        }
        return (int) st.tarik();
    }

    public static void main(String[] args) {
        KonversiEkspresi k = new KonversiEkspresi();

        String ekspresi1 = "8-(3+2)*4";
        String pf1 = k.kePostfix(ekspresi1);
        System.out.println("Infix   : " + ekspresi1);
        System.out.println("Postfix : " + pf1);
        System.out.println("Prefix  : " + k.kePrefix(ekspresi1));
        System.out.println("Hasil   : " + k.hitungPostfix(pf1));

        String ekspresi2 = "(P+Q)*R-S";
        System.out.println("\nInfix   : " + ekspresi2);
        System.out.println("Postfix : " + k.kePostfix(ekspresi2));
        System.out.println("Prefix  : " + k.kePrefix(ekspresi2));
    }
}
