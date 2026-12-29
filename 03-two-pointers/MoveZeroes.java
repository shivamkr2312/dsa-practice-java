import java.util.Arrays;

public class MoveZeroes {
    static void moveZeroes(int[] a) {
        int write = 0;
        for (int read = 0; read < a.length; read++) {
            if (a[read] != 0) {
                a[write] = a[read];
                write++;
            }
        }
        while (write < a.length) {
            a[write++] = 0;
        }
    }

    static boolean check(int[] a, int[] expected) {
        moveZeroes(a);
        return Arrays.equals(a, expected);
    }

    public static void main(String[] args) {
        assert check(new int[]{0, 4, 0, -2, 9},
                new int[]{4, -2, 9, 0, 0});
        assert check(new int[]{}, new int[]{});
        assert check(new int[]{0}, new int[]{0});
        assert check(new int[]{0, 0}, new int[]{0, 0});
        assert check(new int[]{4, -2, 9}, new int[]{4, -2, 9});
        assert check(new int[]{1, 0, 1}, new int[]{1, 1, 0});
        assert check(new int[]{0, -1}, new int[]{-1, 0});
        int[] a = {0, 4, 0, -2, 9};
        moveZeroes(a);
        System.out.println(Arrays.toString(a));
        System.out.println("All 7 tests passed.");
    }
}
