import java.util.Arrays;

public class MinMax {
    static int[] findMinMax(int[] a) {
        if (a.length == 0) {
            throw new IllegalArgumentException("Empty array");
        }

        int min = a[0], max = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] < min) min = a[i];
            if (a[i] > max) max = a[i];
        }
        return new int[]{min, max};
    }

    public static void main(String[] args) {
        assert Arrays.equals(findMinMax(new int[]{4,-3,8,2}),
                             new int[]{-3,8});
        assert Arrays.equals(findMinMax(new int[]{7}),
                             new int[]{7,7});
        assert Arrays.equals(findMinMax(new int[]{-8,-2,-5}),
                             new int[]{-8,-2});
        System.out.println(Arrays.toString(
                findMinMax(new int[]{4,-3,8,2})));
    }
}
