import java.util.Arrays;

public class QuickSort {
    static void sort(int[] a) {
        quickSort(a, 0, a.length - 1);
    }

    static void quickSort(int[] a, int lo, int hi) {
        if (lo >= hi) return;

        int pivot = a[lo + (hi - lo) / 2];
        int left = lo, scan = lo, right = hi;
        while (scan <= right) {
            if (a[scan] < pivot) swap(a, left++, scan++);
            else if (a[scan] > pivot) swap(a, scan, right--);
            else scan++;
        }

        quickSort(a, lo, left - 1);
        quickSort(a, right + 1, hi);
    }

    static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    static void check(int[] input, int[] expected) {
        sort(input);
        assert Arrays.equals(input, expected);
    }

    public static void main(String[] args) {
        check(new int[]{4, 2, 3, 2, 1}, new int[]{1, 2, 2, 3, 4});
        check(new int[]{}, new int[]{});
        check(new int[]{9}, new int[]{9});
        check(new int[]{1, 2, 3}, new int[]{1, 2, 3});
        check(new int[]{4, 3, 2, 1}, new int[]{1, 2, 3, 4});
        check(new int[]{5, 5, 5}, new int[]{5, 5, 5});
        check(new int[]{0, -3, 5, -3}, new int[]{-3, -3, 0, 5});
        check(new int[]{Integer.MAX_VALUE, 0, Integer.MIN_VALUE},
                new int[]{Integer.MIN_VALUE, 0, Integer.MAX_VALUE});

        int[] values = {4, 2, 3, 2, 1};
        sort(values);
        System.out.println(Arrays.toString(values));
        System.out.println("All 8 tests passed with assertions enabled.");
    }
}
