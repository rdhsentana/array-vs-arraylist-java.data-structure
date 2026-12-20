import java.util.ArrayList;
import java.util.Collections;

/**
 * Benchmark sederhana Array dan ArrayList.
 * Waktu yang ditampilkan merupakan rata-rata dari beberapa pengulangan.
 */
public class Comparison {
    private static volatile long sink; // Membantu mencegah hasil operasi diabaikan JVM.

    private static double averageTime(int repetitions, Runnable task) {
        // Warm-up agar JVM mendapat kesempatan melakukan optimasi.
        for (int i = 0; i < Math.min(500, repetitions); i++) task.run();

        long start = System.nanoTime();
        for (int i = 0; i < repetitions; i++) task.run();
        long elapsed = System.nanoTime() - start;
        return (double) elapsed / repetitions; // nanodetik per operasi
    }

    public static void runComparison(int size) {
        final int repetitions = 3000;
        int[] array = new int[size];
        ArrayList<Integer> list = new ArrayList<>(size);

        for (int i = 0; i < size; i++) {
            array[i] = i;
            list.add(i);
        }

        final int target = size - 1;
        final int middle = size / 2;

        double arrayTraversal = averageTime(repetitions, () -> {
            long sum = 0;
            for (int value : array) sum += value;
            sink = sum;
        });

        double listTraversal = averageTime(repetitions, () -> {
            long sum = 0;
            for (int value : list) sum += value;
            sink = sum;
        });

        double arraySearch = averageTime(repetitions, () ->
            sink = ArrayOperations.linearSearch(array, target));

        double listSearch = averageTime(repetitions, () ->
            sink = ArrayListOperations.search(list, target));

        double arrayBinary = averageTime(repetitions, () ->
            sink = ArrayOperations.binarySearch(array, target));

        double listBinary = averageTime(repetitions, () ->
            sink = ArrayListOperations.binarySearch(list, target));

        // Setiap iterasi memakai salinan agar ukuran data awal tetap sama.
        double arrayInsert = averageTime(repetitions, () -> {
            int[] copy = array.clone();
            int[] changed = ArrayOperations.insert(copy, middle, -1);
            sink = changed[middle];
        });

        double listInsert = averageTime(repetitions, () -> {
            ArrayList<Integer> copy = new ArrayList<>(list);
            copy.add(middle, -1);
            sink = copy.get(middle);
        });

        double arrayDelete = averageTime(repetitions, () -> {
            int[] changed = ArrayOperations.delete(array, middle);
            sink = changed.length;
        });

        double listDelete = averageTime(repetitions, () -> {
            ArrayList<Integer> copy = new ArrayList<>(list);
            copy.remove(middle);
            sink = copy.size();
        });

        System.out.println("\\nUkuran data: " + size + " elemen (rata-rata " + repetitions + " pengulangan)");
        System.out.printf("%-22s %18s %18s%n", "Operasi", "Array (ns/op)", "ArrayList (ns/op)");
        System.out.println("----------------------------------------------------------------");
        printRow("Traversal", arrayTraversal, listTraversal);
        printRow("Linear Search", arraySearch, listSearch);
        printRow("Binary Search", arrayBinary, listBinary);
        printRow("Insertion tengah*", arrayInsert, listInsert);
        printRow("Deletion tengah*", arrayDelete, listDelete);
        System.out.println("*Insertion/deletion mencakup pembuatan salinan agar setiap pengujian dimulai dari data awal.");
    }

    private static void printRow(String label, double arrayTime, double listTime) {
        System.out.printf("%-22s %18.2f %18.2f%n", label, arrayTime, listTime);
    }
}
