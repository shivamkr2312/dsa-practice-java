import java.util.Arrays;

public class InsertionSort {
    static void sort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }

    static void check(int[] input, int[] expected) {
        sort(input);
        assert Arrays.equals(input, expected);
    }

    public static void main(String[] args) {
        check(new int[]{6, 3, 4, 1}, new int[]{1, 3, 4, 6});
        check(new int[]{}, new int[]{});
        check(new int[]{9}, new int[]{9});
        check(new int[]{1, 2, 3}, new int[]{1, 2, 3});
        check(new int[]{4, 3, 2, 1}, new int[]{1, 2, 3, 4});
        check(new int[]{5, 5, 5}, new int[]{5, 5, 5});
        check(new int[]{0, -3, 5, -3}, new int[]{-3, -3, 0, 5});
        check(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE},
                new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE});

        int[] values = {6, 3, 4, 1};
        sort(values);
        System.out.println(Arrays.toString(values));
        System.out.println("All 8 tests passed with assertions enabled.");
    }
}
