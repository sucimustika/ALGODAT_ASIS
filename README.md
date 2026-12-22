<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:ff512f,100:f09819&height=200&section=header&text=ALGODAT%20Java&fontSize=60&fontColor=ffffff&animation=fadeIn&fontAlignY=38&desc=Algoritma%20dan%20Struktur%20Data%20%7C%20Tugas%20Asistensi&descAlignY=60&descSize=18" alt="header"/>

<br/>

<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=22&pause=1000&color=F09819&center=true&vCenter=true&width=650&lines=Implementasi+Struktur+Data+%26+Algoritma+di+Java;Linked+List%2C+Stack%2C+Queue%2C+Tree%2C+%26+Graph;Sorting%2C+Searching%2C+Huffman%2C+%26+Infix-Postfix" alt="Typing SVG"/>

<br/>

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Topic](https://img.shields.io/badge/Materi-ALGODAT-blue?style=for-the-badge)
![Files](https://img.shields.io/badge/Program-14%20File%20Java-success?style=for-the-badge)
![License](https://img.shields.io/badge/Tugas-Asistensi-orange?style=for-the-badge)

</div>

---

## 👤 Identitas Mahasiswa

| 📌 Keterangan | 📝 Data |
|:--------------|:--------|
| **Nama** | *(Isi Nama Kamu)* |
| **NIM** | *(Isi NIM Kamu)* |
| **Kelas** | *(Isi Kelas Kamu)* |
| **Mata Kuliah** | *Algoritma & Struktur Data (ALGODAT)* |

---

## 📖 Tentang Repository

Folder **Asisuci** ini berisi kumpulan implementasi struktur data dan algoritma menggunakan bahasa **Java** untuk tugas asistensi mata kuliah **Algoritma & Struktur Data**. Materi yang dicakup mulai dari struktur data linear dasar hingga struktur non-linear serta algoritma pencarian dan pengurutan.

> 🧩 **Cakupan Utama:**
>
> **Linked List** • **Stack** • **Queue** • **Sorting** • **Searching** • **Tree & Huffman** • **Graph**

---

## ✨ Materi & Fitur Utama

- 🔗 **Linked List**: Implementasi *Single*, *Double* (mandiri & *inheritance* dari `Single`), dan *Circular Linked List* lengkap dengan operasi sisip dan buang di depan, tengah, maupun belakang
- 📚 **Stack (LIFO)**: Implementasi dasar serta aplikasi nyata untuk validasi tanda kurung (`CekKurung`), konversi *Infix–Postfix–Prefix*, dan evaluasi ekspresi matematika
- 🚶 **Queue (FIFO)**: Implementasi antrian berbasis Linked List dengan operasi `enqueue`, `dequeue`, dan `depan`
- 🔃 **Sorting**: 6 algoritma pengurutan (*Bubble, Selection, Insertion, Shell, Quick Lomuto, Merge*) dalam mode *Ascending* & *Descending* beserta penghitung *banding* dan *tukar*
- 🔍 **Searching**: *Binary Search* secara rekursif dengan pelacakan `jumlahCek`
- 🌳 **Tree**: *Binary Search Tree* (traversal *Pre-Order, In-Order, Post-Order*, `jumlahNode`, `tinggiPohon`, `apakahLengkap`) dan *Huffman Tree* menggunakan `PriorityQueue`
- 🕸️ **Graph**: Representasi *Adjacency List* manual tanpa library beserta penelusuran `telusurBFS` dan `telusurDFS`

---

## 🔀 Peta Materi & Arsitektur Kode

Klik bagian di bawah untuk membuka detailnya 👇

<details open>
<summary><b>📊 Peta Struktur Data & Algoritma</b></summary>

<br/>

```mermaid
flowchart TD
    A([🚀 ALGODAT Java]) --> B[Struktur Linear]
    A --> C[Algoritma Dasar]
    A --> D[Struktur Non-Linear]

    B --> B1["Linked List: Single, Double, DoubleExtend, Circular"]
    B --> B2["Stack: Stack, CekKurung, KonversiEkspresi, StackInfixPostfix"]
    B --> B3["Queue: Queue"]

    C --> C1["Sorting: bubble, selection, insertion, shell, quick, merge"]
    C --> C2["Searching: SearchRekursif (cariBiner)"]

    D --> D1["Tree: BinaryTree, HuffmanTree"]
    D --> D2["Graph: GrafSimple (telusurBFS & telusurDFS)"]
```

</details>

<details>
<summary><b>🧱 Hirarki Pewarisan (Inheritance) Antar Class</b></summary>

<br/>

```mermaid
classDiagram
    Single <|-- DoubleExtend : extends
    Single <|-- Stack : extends
    Single <|-- Queue : extends
    Stack <|-- CekKurung : extends

    class Single {
        +Simpul awal
        +sisipDepan(nilaiBaru)
        +sisipSetelah(patokan, nilaiBaru)
        +sisipBelakang(nilaiBaru)
        +buangDepan()
        +buangData(target)
        +buangBelakang()
        +cetak()
    }
    class DoubleExtend {
        +cetakMundur()
    }
    class Stack {
        +dorong(nilaiBaru)
        +tarik()
        +lihatAtas()
        +kosong()
        +bersihkan()
    }
    class Queue {
        +enqueue(nilaiBaru)
        +dequeue()
        +depan()
        +kosong()
        +bersihkan()
    }
    class CekKurung {
        +validasi(teks)
    }
```

</details>

<details>
<summary><b>📚 Daftar Lengkap File & Penjelasan</b></summary>

<br/>

| No | File | Topik | Ringkasan Implementasi |
|:--:|:-----|:------|:-----------------------|
| 1 | `Single.java` | Single Linked List | Node `Simpul` 1 arah (`lanjut`), operasi sisip & buang depan, tengah, belakang |
| 2 | `Double.java` | Double Linked List | Node `SimpulGanda` 2 arah (`kanan` & `kiri`), bisa `cetakMaju` & `cetakMundur` |
| 3 | `DoubleExtend.java` | Double Linked List | Node `SimpulGandaTurunan extends Simpul` dan `DoubleExtend extends Single` |
| 4 | `Circular.java` | Circular Linked List | Node `SimpulMelingkar`, node terakhir menunjuk kembali ke `awal` |
| 5 | `Stack.java` | Stack (LIFO) | Mewarisi `Single`; menyediakan `dorong`, `tarik`, `lihatAtas`, `kosong`, `bersihkan` |
| 6 | `CekKurung.java` | Aplikasi Stack | Mewarisi `Stack`; memvalidasi keseimbangan tanda kurung `()`, `[]`, `{}` |
| 7 | `KonversiEkspresi.java` | Aplikasi Stack | Konversi `kePostfix`, `kePrefix`, dan `hitungPostfix` memakai `Stack` & `StringBuilder` |
| 8 | `StackInfixPostfix.java` | Aplikasi Stack | Implementasi mandiri `TumpukanArray` untuk `ubahKePostfix` & `evaluasi` |
| 9 | `Queue.java` | Queue (FIFO) | Mewarisi `Single`; menyediakan `enqueue`, `dequeue`, `depan`, `kosong`, `bersihkan` |
| 10 | `Sorting.java` | Sorting | 6 algoritma (*bubble, selection, insertion, shell, quick Lomuto, merge*) + hitung banding & tukar |
| 11 | `SearchRekursif.java` | Searching | *Binary Search* rekursif (`cariBiner`) pada larik terurut + hitung `jumlahCek` |
| 12 | `BinaryTree.java` | Binary Tree | Node `SimpulPohon`; `tambah`, `preorder`, `inorder`, `postorder`, `jumlahNode`, `tinggiPohon`, `apakahLengkap` |
| 13 | `HuffmanTree.java` | Huffman Coding | Membangun pohon kompresi memakai `PriorityQueue<SimpulHuffman>` & mencetak sandi biner |
| 14 | `GrafSimple.java` | Graph | *Undirected graph* manual (`SimpulAdj[]` & `AntrianBFS`) tanpa library eksternal |

</details>

---

## 🧪 Contoh Pengujian & Output Program

| Program | Input / Data Uji | Output Utama |
|:--------|:-----------------|:-------------|
| `Sorting` | `{42, 17, 89, 23, 56, 11, 74, 38}` | Terurut *Ascending* `[11, 17, 23, 38, 42, 56, 74, 89]` & *Descending* beserta jumlah *Banding* / *Tukar* |
| `SearchRekursif` | Larik `{5, 14, 22, 31, 45, 59, 73, 88}`, cari `59` | Ada di indeks ke-`5` (total pengecekan: `2`) |
| `KonversiEkspresi` | `"8-(3+2)*4"` | Postfix: `8 3 2 + 4 * -` \| Prefix: `- 8 * + 3 2 4` \| Hasil: `-12` |
| `StackInfixPostfix` | `"9-(2+4)*2"` | Postfix: `9 2 4 + 2 * -` \| Hasil: `-3` |
| `CekKurung` | `"{a*(b+[c-d])}"` vs `"{(])"` | `VALID` vs `TIDAK VALID` |
| `BinaryTree` | `{50, 30, 70, 20, 40, 60, 80}` | *In-Order*: `20 30 40 50 60 70 80` \| *Jumlah Node*: `7` \| *Tinggi*: `3` |
| `HuffmanTree` | Karakter `P–T`, bobot `{4, 7, 10, 15, 20}` | Sandi biner optimal untuk tiap karakter (`0` ke kiri, `1` ke kanan) |
| `GrafSimple` | 5 simpul (`0–4`), mulai dari `0` | BFS: `0 1 3 2 4` \| DFS: `0 1 2 4 3` |

---

## 🚀 Cara Menjalankan

<details open>
<summary><b>💻 Lewat Terminal / CMD</b></summary>

<br/>

```bash
# 1. Pastikan Java (JDK 8 atau lebih baru) sudah terpasang
java -version

# 2. Compile semua file Java sekaligus (karena ada class yang saling mewarisi)
javac *.java

# 3. Jalankan salah satu program yang diinginkan, misalnya:
java Sorting
java SearchRekursif
java StackInfixPostfix
java GrafSimple
```

</details>

<details>
<summary><b>🧰 Lewat IDE (VS Code / IntelliJ / NetBeans / Eclipse)</b></summary>

<br/>

1. Buka folder `Asisuci` di IDE Java pilihan kamu
2. Pastikan seluruh file `.java` berada dalam satu folder/package yang sama agar class turunan (`Stack`, `Queue`, `DoubleExtend`, `CekKurung`) dapat mengenali `Single`
3. Buka salah satu file yang memiliki method `main`, lalu klik **Run**

</details>

---

## 📁 Struktur Folder

```text
📦 Asisuci
 ┣ 📜 BinaryTree.java
 ┣ 📜 CekKurung.java
 ┣ 📜 Circular.java
 ┣ 📜 Double.java
 ┣ 📜 DoubleExtend.java
 ┣ 📜 GrafSimple.java
 ┣ 📜 HuffmanTree.java
 ┣ 📜 KonversiEkspresi.java
 ┣ 📜 Queue.java
 ┣ 📜 SearchRekursif.java
 ┣ 📜 Single.java
 ┣ 📜 Sorting.java
 ┣ 📜 Stack.java
 ┣ 📜 StackInfixPostfix.java
 ┗ 📄 README.md
```

---

<div align="center">

### 🙌 Terima Kasih!

*Dibuat dengan ☕ dan Java oleh* **(Isi Nama Kamu)**

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:f09819,100:ff512f&height=120&section=footer" alt="footer"/>

</div>
