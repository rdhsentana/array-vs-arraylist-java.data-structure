import java.util.Arrays;

/**
 * Kumpulan operasi dasar pada array bertipe int.
 * Operasi insertion dan deletion menghasilkan array baru karena ukuran
 * array di Java bersifat tetap.
 */
public class ArrayOperations {

    // Menampilkan seluruh elemen array.
    public static void traverse(int[] data) {
        System.out.println(Arrays.toString(data));
    }

    // Mencari nilai dari awal sampai akhir. Mengembalikan -1 jika tidak ditemukan.
    public static int linearSearch(int[] data, int target) {
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) return i;
        }
        return -1;
    }

    // Binary search hanya benar jika array sudah terurut menaik.
    public static int binarySearch(int[] sortedData, int target) {
        int low = 0;
        int high = sortedData.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (sortedData[mid] == target) return mid;
            if (sortedData[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    // Menyisipkan nilai pada indeks tertentu dan mengembalikan array baru.
    public static int[] insert(int[] data, int index, int value) {
        if (index < 0 || index > data.length)
            throw new IndexOutOfBoundsException("Indeks penyisipan tidak valid.");

        int[] result = new int[data.length + 1];
        System.arraycopy(data, 0, result, 0, index);
        result[index] = value;
        System.arraycopy(data, index, result, index + 1, data.length - index);
        return result;
    }

    // Menghapus elemen pada indeks tertentu dan mengembalikan array baru.
    public static int[] delete(int[] data, int index) {
        if (index < 0 || index >= data.length)
            throw new IndexOutOfBoundsException("Indeks penghapusan tidak valid.");

        int[] result = new int[data.length - 1];
        System.arraycopy(data, 0, result, 0, index);
        System.arraycopy(data, index + 1, result, index, data.length - index - 1);
        return result;
    }
}
