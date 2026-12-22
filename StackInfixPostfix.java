public class StackInfixPostfix {

    static class TumpukanArray {
        int[] isi = new int[100];
        int puncak = -1;

        void dorong(int nilai) {
            isi[++puncak] = nilai;
        }

        int tarik() {
            return isi[puncak--];
        }

        int intip() {
            return isi[puncak];
        }

        boolean kosong() {
            return puncak == -1;
        }
    }

    static int bobot(char op) {
        switch (op) {
            case '^': return 3;
            case '*':
            case '/': return 2;
            case '+':
            case '-': return 1;
            default: return 0;
        }
    }

    static String ubahKePostfix(String infix) {
        TumpukanArray stack = new TumpukanArray();
        StringBuilder hasil = new StringBuilder();

        for (int i = 0; i < infix.length(); i++) {
            char ch = infix.charAt(i);
            if (ch == ' ') continue;

            if (Character.isLetterOrDigit(ch)) {
                hasil.append(ch).append(' ');
            } else if (ch == '(') {
                stack.dorong(ch);
            } else if (ch == ')') {
                while (!stack.kosong() && stack.intip() != '(') {
                    hasil.append((char) stack.tarik()).append(' ');
                }
                stack.tarik();
            } else {
                while (!stack.kosong() && stack.intip() != '('
                        && bobot((char) stack.intip()) >= bobot(ch)) {
                    hasil.append((char) stack.tarik()).append(' ');
                }
                stack.dorong(ch);
            }
        }

        while (!stack.kosong()) {
            hasil.append((char) stack.tarik()).append(' ');
        }
        return hasil.toString().trim();
    }

    static int evaluasi(String postfix) {
        TumpukanArray stack = new TumpukanArray();

        for (int i = 0; i < postfix.length(); i++) {
            char ch = postfix.charAt(i);
            if (ch == ' ') continue;

            if (Character.isDigit(ch)) {
                stack.dorong(ch - '0');
            } else {
                int kanan = stack.tarik();
                int kiri = stack.tarik();
                switch (ch) {
                    case '+': stack.dorong(kiri + kanan); break;
                    case '-': stack.dorong(kiri - kanan); break;
                    case '*': stack.dorong(kiri * kanan); break;
                    case '/': stack.dorong(kiri / kanan); break;
                    case '^': stack.dorong((int) Math.pow(kiri, kanan)); break;
                }
            }
        }
        return stack.tarik();
    }

    public static void main(String[] args) {
        String kasus1 = "9-(2+4)*2";
        String postfix1 = ubahKePostfix(kasus1);
        System.out.println("Infix   : " + kasus1);
        System.out.println("Postfix : " + postfix1);
        System.out.println("Hasil   : " + evaluasi(postfix1));

        String kasus2 = "(X+Y)*Z";
        System.out.println("\nInfix   : " + kasus2);
        System.out.println("Postfix : " + ubahKePostfix(kasus2));
    }
}
