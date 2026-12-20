import java.util.ArrayList;
import java.util.Collections;

/**
 * Kumpulan operasi dasar pada ArrayList bertipe Integer.
 */
public class ArrayListOperations {

    // Menambahkan elemen ke akhir ArrayList.
    public static void add(ArrayList<Integer> data, int value) {
        data.add(value);
    }

    // Menghapus elemen berdasarkan indeks dan mengembalikan nilainya.
    public static int remove(ArrayList<Integer> data, int index) {
        return data.remove(index);
    }

    // Mencari nilai dan mengembalikan indeks pertama; -1 jika tidak ditemukan.
    public static int search(ArrayList<Integer> data, int target) {
        return data.indexOf(target);
    }

    // Mengurutkan elemen secara menaik.
    public static void sort(ArrayList<Integer> data) {
        Collections.sort(data);
    }

    // Binary search pada ArrayList yang sudah terurut.
    public static int binarySearch(ArrayList<Integer> sortedData, int target) {
        return Collections.binarySearch(sortedData, target);
    }
}
