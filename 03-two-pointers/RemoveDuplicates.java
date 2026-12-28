import java.util.Arrays;

public class RemoveDuplicates {
    static int uniquePrefix(int[] a) {
        if (a.length == 0) return 0;
        int write = 1;
        for (int read = 1; read < a.length; read++) {
            if (a[read] != a[write - 1]) {
                a[write] = a[read];
                write++;
            }
        }
        return write;
    }

    static boolean check(int[] a, int[] expected) {
        int k = uniquePrefix(a);
        return k == expected.length &&
                Arrays.equals(Arrays.copyOf(a, k), expected);
    }

    public static void main(String[] args) {
        assert check(new int[]{-2, -2, 1, 1, 4, 7, 7},
                new int[]{-2, 1, 4, 7});
        assert check(new int[]{}, new int[]{});
        assert check(new int[]{5}, new int[]{5});
        assert check(new int[]{1, 1, 1}, new int[]{1});
        assert check(new int[]{-3, 0, 8}, new int[]{-3, 0, 8});
        assert check(new int[]{0, 0, 2, 2}, new int[]{0, 2});
        int[] a = {-2, -2, 1, 1, 4, 7, 7};
        int k = uniquePrefix(a);
        System.out.println("k = " + k);
        System.out.println(Arrays.toString(Arrays.copyOf(a, k)));
        System.out.println("All 6 tests passed.");
    }
}
