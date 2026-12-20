import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== DEMONSTRASI OPERASI ARRAY DAN ARRAYLIST ===");

        int[] array = {10, 20, 30, 40, 50};
        ArrayList<Integer> list = new ArrayList<>(
            Arrays.asList(10, 20, 30, 40, 50)
        );

        System.out.print("Array traversal: ");
        ArrayOperations.traverse(array);
        System.out.println("ArrayList traversal: " + list);

        int target = 30;
        System.out.println("Linear search 30 pada Array: indeks "
            + ArrayOperations.linearSearch(array, target));
        System.out.println("Search 30 pada ArrayList: indeks "
            + ArrayListOperations.search(list, target));
        System.out.println("Binary search 30 pada Array: indeks "
            + ArrayOperations.binarySearch(array, target));
        System.out.println("Binary search 30 pada ArrayList: indeks "
            + ArrayListOperations.binarySearch(list, target));

        array = ArrayOperations.insert(array, 2, 25);
        list.add(2, 25);
        System.out.println("Array setelah insertion: " + Arrays.toString(array));
        System.out.println("ArrayList setelah insertion: " + list);

        array = ArrayOperations.delete(array, 2);
        list.remove(2);
        System.out.println("Array setelah deletion: " + Arrays.toString(array));
        System.out.println("ArrayList setelah deletion: " + list);

        ArrayList<Integer> unsorted = new ArrayList<>(
            Arrays.asList(40, 10, 30, 20, 50)
        );
        ArrayListOperations.sort(unsorted);
        System.out.println("ArrayList setelah sorting: " + unsorted);

        System.out.println("\\n=== PERBANDINGAN KINERJA ===");
        Comparison.runComparison(1000);
    }
}
