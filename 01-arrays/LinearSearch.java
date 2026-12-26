public class LinearSearch {
    static int firstIndex(int[] a, int target) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] a = {9, 4, 7, 4, -2};
        assert firstIndex(a, 4) == 1;
        assert firstIndex(a, 9) == 0;
        assert firstIndex(a, -2) == 4;
        assert firstIndex(a, 6) == -1;
        assert firstIndex(new int[]{}, 4) == -1;
        assert firstIndex(new int[]{5}, 5) == 0;
        System.out.println(firstIndex(a, 4));
        System.out.println("All 6 tests passed.");
    }
}
