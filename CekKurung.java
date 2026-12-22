public class CekKurung extends Stack {

    public boolean validasi(String teks) {
        bersihkan();

        for (int idx = 0; idx < teks.length(); idx++) {
            char karakter = teks.charAt(idx);

            if (karakter == '(' || karakter == '[' || karakter == '{') {
                dorong(karakter);
            } else if (karakter == ')' || karakter == ']' || karakter == '}') {
                if (kosong()) {
                    return false;
                }
                char pembuka = (char) tarik();
                boolean cocok = (karakter == ')' && pembuka == '(')
                             || (karakter == ']' && pembuka == '[')
                             || (karakter == '}' && pembuka == '{');
                if (!cocok) {
                    return false;
                }
            }
        }
        return kosong();
    }

    public static void main(String[] args) {
        CekKurung cek = new CekKurung();
        String[] uji = {"{a*(b+[c-d])}", "([{}])", "{(])", "((a+b)"};

        for (String ekspresi : uji) {
            System.out.println(ekspresi + " -> " + (cek.validasi(ekspresi) ? "VALID" : "TIDAK VALID"));
        }
    }
}
