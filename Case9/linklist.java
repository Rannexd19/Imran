package Case9;

import java.util.LinkedList; /// mengganti dari java.util.ArrayList menjadi java.util.LinkedList

public class linklist {
    public static void main(String[] args) {
        LinkedList <String> students = new LinkedList<>(); // Mengganti ArrayList menjadi LinkedList
        students.addFirst("Arwa"); // addFirst tidak ada dalam arraylist, kegunaan addFist dalam LnkedList adalah untuk menambhakan indeks pertama  
        students.add("Maryam");
        students.add("Yusuf");
        students.add("Joseph");
        students.addLast("Neva"); // addFirst tidak ada dalam arraylist, kegunaan addLast dalam LnkedList adalah untuk menambhakan indeks terakhir

        System.out.println(students.getFirst()); /// getFirts dalam linkedlist berfungsing untuk mengambil indeks pertama yaitu Arwa
        System.out.println(students.getLast()); //getLast dalam linkedlist berfungsing untuk mengambil indeks terakhir yaitu Neva
        System.out.println(students.get(2)); // get(index) ArrayList sama secara sintaks dengan LinkedList, namun berbeda performa 
                                            // ArrayList langsung lompat ke indeksnya. Sedangkan LinkedList Harus menelusuri node dari awal/akhir sampai indeks tersebut
        System.out.println(students.size()); // jumlah data dari linkedList yaitu ada 5

        for (String name:students) { // sama aja menampilkan semua data dari linkedlist
            System.out.println(name);
        }

        students.remove(3); //remove(indeks) kegunaan nya sama yaitu menghapus indkes ke 3 
                            // namun dalam arraylist elemenn setelah nya harus digeser 
                            // sebelum [arwa] [maryam] [Yusuf] [joseph] [Neva]
                            // indeks:    0       1       2        3       4
                            // sesudah [arwa] [maryam] [Yusuf] [Neva]
                            // indeks:    0       1       2      3
                            // Sedangkan linkelist tinggal memutus dan sambung pointer node (setelah node ditemukan)
        for (String name:students) { //foreach in JAVA
            System.out.println(name);
        }

        students.set(3,"Dalia"); //set (indeks, value) sama secara sintaks (ganti Neva -> Dalia)
                                // ArrayList hanya satu langkah/Langsung 0(1). Sedangkan Linkedlist 0(n) harus mencari node nya terlebih dahulu
        for (String name:students) { 
            System.out.println(name);
        }

        students.clear(); // kegunaan nya sama, mengosongkan seluruh isi list
        System.out.print(students.size());
    }
}
    
/// Menggunakan ArrayList lebih baik ketika kita membutuhkan akses ceapt ke elemen berdasarkan indeks
/// Sedangkan linkedlist lebih baik ketika kita sering menambahkan atau menghapus elemen di tenggah daftar, lebih efisien karena hanya perlu menggubah referensi pointer 
/// Sedangkan ArrayList Harus memindahkan elemen" lainnya.
