import java.util.*;


public class ArraysMethodsDemo {

    public static void main(String[] args) {
        // 1. sort()
        int[] arr = {5, 2, 8, 1};
        Arrays.sort(arr);
        System.out.println("Sorted: " + Arrays.toString(arr)); // [1, 2, 5, 8]

        // 2. binarySearch()
        int index = Arrays.binarySearch(arr, 5);
        System.out.println("Index of 5: " + index); // 2

        // 3. copyOf()
        int[] copy = Arrays.copyOf(arr, 6);
        System.out.println("copyOf: " + Arrays.toString(copy)); // [1, 2, 5, 8, 0, 0]

        // 4. copyOfRange()
        int[] range = Arrays.copyOfRange(arr, 1, 3);
        System.out.println("copyOfRange: " + Arrays.toString(range)); // [2, 5]

        // 5. equals()
        int[] arr2 = {1, 2, 5, 8};
        System.out.println("Equals: " + Arrays.equals(arr, arr2)); // true

        // 6. fill()
        int[] filled = new int[5];
        Arrays.fill(filled, 42);
        System.out.println("Filled: " + Arrays.toString(filled)); // [42, 42, 42, 42, 42]

        // 7. toString()
        System.out.println("toString: " + Arrays.toString(arr)); // [1, 2, 5, 8]

        // 8. deepToString()
        int[][] deepArr = {{1, 2}, {3, 4}};
        System.out.println("deepToString: " + Arrays.deepToString(deepArr)); // [[1, 2], [3, 4]]

        // 9. asList()
        String[] strArr = {"a", "b", "c"};
        List<String> list = Arrays.asList(strArr);
        System.out.println("asList: " + list); // [a, b, c]

        // 10. setAll()
        int[] setAllArr = new int[5];
        Arrays.setAll(setAllArr, i -> i * 2);
        System.out.println("setAll: " + Arrays.toString(setAllArr)); // [0, 2, 4, 6, 8]

        // 11. parallelSort()
        int[] toSort = {9, 1, 4, 2};
        Arrays.parallelSort(toSort);
        System.out.println("parallelSort: " + Arrays.toString(toSort)); // [1, 2, 4, 9]

        // 12. stream()
        int[] streamArr = {1, 2, 3, 4, 5};
        int sum = Arrays.stream(streamArr).sum();
        System.out.println("Sum using stream: " + sum); // 15

        // 13. hashCode()
        System.out.println("HashCode: " + Arrays.hashCode(arr)); // hash code int

        // 14. mismatch()
        int[] m1 = {1, 2, 3};
        int[] m2 = {1, 2, 4};
        int mismatch = Arrays.mismatch(m1, m2);
        System.out.println("Mismatch at index: " + mismatch); // 2

        // 15. deepEquals()
        int[][] d1 = {{1, 2}, {3, 4}};
        int[][] d2 = {{1, 2}, {3, 4}};
        System.out.println("deepEquals: " + Arrays.deepEquals(d1, d2)); // true
    }
}
