public class Sorting {
    private int jumlahBanding;
    private int jumlahTukar;

    private void resetCounter() {
        jumlahBanding = 0;
        jumlahTukar = 0;
    }

    private boolean cekUrutan(int a, int b, boolean naik) {
        jumlahBanding++;
        return naik ? (a > b) : (a < b);
    }

    private void swap(int[] arr, int i, int j) {
        int sementara = arr[i];
        arr[i] = arr[j];
        arr[j] = sementara;
        jumlahTukar++;
    }

    private void tampilArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    private void tampilRingkasan(String metode, int[] arr, boolean naik) {
        System.out.println(metode + (naik ? " (Ascending)" : " (Descending)"));
        System.out.print("  Data     : ");
        tampilArray(arr);
        System.out.println("  Banding  : " + jumlahBanding + " | Tukar : " + jumlahTukar + "\n");
    }

    public void bubble(int[] sumber, boolean naik) {
        int[] arr = sumber.clone();
        resetCounter();
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean berubah = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (cekUrutan(arr[j], arr[j + 1], naik)) {
                    swap(arr, j, j + 1);
                    berubah = true;
                }
            }
            if (!berubah) break;
        }
        tampilRingkasan("Bubble Sort", arr, naik);
    }

    public void selection(int[] sumber, boolean naik) {
        int[] arr = sumber.clone();
        resetCounter();
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int terpilih = i;
            for (int j = i + 1; j < n; j++) {
                if (cekUrutan(arr[terpilih], arr[j], naik)) {
                    terpilih = j;
                }
            }
            if (terpilih != i) swap(arr, i, terpilih);
        }
        tampilRingkasan("Selection Sort", arr, naik);
    }

    public void insertion(int[] sumber, boolean naik) {
        int[] arr = sumber.clone();
        resetCounter();
        for (int i = 1; i < arr.length; i++) {
            int sisip = arr[i];
            int j = i - 1;
            while (j >= 0 && cekUrutan(arr[j], sisip, naik)) {
                arr[j + 1] = arr[j];
                jumlahTukar++;
                j--;
            }
            arr[j + 1] = sisip;
        }
        tampilRingkasan("Insertion Sort", arr, naik);
    }

    public void shell(int[] sumber, boolean naik) {
        int[] arr = sumber.clone();
        resetCounter();
        int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j = i;
                while (j >= gap && cekUrutan(arr[j - gap], temp, naik)) {
                    arr[j] = arr[j - gap];
                    jumlahTukar++;
                    j -= gap;
                }
                arr[j] = temp;
            }
        }
        tampilRingkasan("Shell Sort", arr, naik);
    }

    public void quick(int[] sumber, boolean naik) {
        int[] arr = sumber.clone();
        resetCounter();
        quickRekursif(arr, 0, arr.length - 1, naik);
        tampilRingkasan("Quick Sort", arr, naik);
    }

    private void quickRekursif(int[] arr, int kiri, int kanan, boolean naik) {
        if (kiri >= kanan) return;
        int posisiPivot = partisiLomuto(arr, kiri, kanan, naik);
        quickRekursif(arr, kiri, posisiPivot - 1, naik);
        quickRekursif(arr, posisiPivot + 1, kanan, naik);
    }

    private int partisiLomuto(int[] arr, int kiri, int kanan, boolean naik) {
        int pivot = arr[kanan];
        int i = kiri - 1;
        for (int j = kiri; j < kanan; j++) {
            if (!cekUrutan(arr[j], pivot, naik)) {
                i++;
                if (i != j) swap(arr, i, j);
            }
        }
        if (i + 1 != kanan) swap(arr, i + 1, kanan);
        return i + 1;
    }

    public void merge(int[] sumber, boolean naik) {
        int[] arr = sumber.clone();
        resetCounter();
        mergeRekursif(arr, 0, arr.length - 1, naik);
        tampilRingkasan("Merge Sort", arr, naik);
    }

    private void mergeRekursif(int[] arr, int kiri, int kanan, boolean naik) {
        if (kiri >= kanan) return;
        int tengah = kiri + (kanan - kiri) / 2;
        mergeRekursif(arr, kiri, tengah, naik);
        mergeRekursif(arr, tengah + 1, kanan, naik);
        gabungkan(arr, kiri, tengah, kanan, naik);
    }

    private void gabungkan(int[] arr, int kiri, int tengah, int kanan, boolean naik) {
        int[] temp = new int[kanan - kiri + 1];
        int i = kiri, j = tengah + 1, k = 0;

        while (i <= tengah && j <= kanan) {
            if (!cekUrutan(arr[i], arr[j], naik)) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
            jumlahTukar++;
        }
        while (i <= tengah) {
            temp[k++] = arr[i++];
            jumlahTukar++;
        }
        while (j <= kanan) {
            temp[k++] = arr[j++];
            jumlahTukar++;
        }
        for (int p = 0; p < temp.length; p++) {
            arr[kiri + p] = temp[p];
        }
    }

    public static void main(String[] args) {
        Sorting sorter = new Sorting();
        int[] angka = {42, 17, 89, 23, 56, 11, 74, 38};

        System.out.print("Data Awal : ");
        sorter.tampilArray(angka);
        System.out.println();

        sorter.bubble(angka, true);
        sorter.selection(angka, true);
        sorter.insertion(angka, true);
        sorter.shell(angka, true);
        sorter.quick(angka, true);
        sorter.merge(angka, true);

        sorter.bubble(angka, false);
        sorter.selection(angka, false);
        sorter.insertion(angka, false);
        sorter.shell(angka, false);
        sorter.quick(angka, false);
        sorter.merge(angka, false);
    }
}
