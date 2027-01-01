import java.util.Arrays;

public class SelectionSort {
    static void sort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                int temp = a[i];
                a[i] = a[minIndex];
                a[minIndex] = temp;
            }
        }
    }

    static void check(int[] input, int[] expected) {
        sort(input);
        assert Arrays.equals(input, expected);
    }

    public static void main(String[] args) {
        check(new int[]{7, 2, 5, 2}, new int[]{2, 2, 5, 7});
        check(new int[]{}, new int[]{});
        check(new int[]{9}, new int[]{9});
        check(new int[]{1, 2, 3}, new int[]{1, 2, 3});
        check(new int[]{4, 3, 2, 1}, new int[]{1, 2, 3, 4});
        check(new int[]{5, 5, 5}, new int[]{5, 5, 5});
        check(new int[]{0, -3, 5}, new int[]{-3, 0, 5});
        check(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE},
                new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE});

        int[] values = {7, 2, 5, 2};
        sort(values);
        System.out.println(Arrays.toString(values));
        System.out.println("All 8 tests passed with assertions enabled.");
    }
}
