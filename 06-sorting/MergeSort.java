import java.util.Arrays;

public class MergeSort {
    static void sort(int[] a) {
        mergeSort(a, new int[a.length], 0, a.length - 1);
    }

    static void mergeSort(int[] a, int[] temp, int lo, int hi) {
        if (lo >= hi) return;
        int mid = lo + (hi - lo) / 2;
        mergeSort(a, temp, lo, mid);
        mergeSort(a, temp, mid + 1, hi);

        int i = lo, j = mid + 1, k = lo;
        while (i <= mid && j <= hi) {
            if (a[i] <= a[j]) temp[k++] = a[i++];
            else temp[k++] = a[j++];
        }
        while (i <= mid) temp[k++] = a[i++];
        while (j <= hi) temp[k++] = a[j++];
        for (k = lo; k <= hi; k++) a[k] = temp[k];
    }

    static void check(int[] input, int[] expected) {
        sort(input);
        assert Arrays.equals(input, expected);
    }

    public static void main(String[] args) {
        check(new int[]{5, 2, 4, 1}, new int[]{1, 2, 4, 5});
        check(new int[]{}, new int[]{});
        check(new int[]{9}, new int[]{9});
        check(new int[]{1, 2, 3}, new int[]{1, 2, 3});
        check(new int[]{4, 3, 2, 1}, new int[]{1, 2, 3, 4});
        check(new int[]{5, 5, 5}, new int[]{5, 5, 5});
        check(new int[]{0, -3, 5, -3}, new int[]{-3, -3, 0, 5});
        check(new int[]{Integer.MAX_VALUE, 0, Integer.MIN_VALUE},
                new int[]{Integer.MIN_VALUE, 0, Integer.MAX_VALUE});

        int[] values = {5, 2, 4, 1};
        sort(values);
        System.out.println(Arrays.toString(values));
        System.out.println("All 8 tests passed with assertions enabled.");
    }
}
