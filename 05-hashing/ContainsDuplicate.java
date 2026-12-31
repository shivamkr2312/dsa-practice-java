import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {
    static boolean containsDuplicate(int[] a) {
        Set<Integer> seen = new HashSet<>();
        for (int value : a) {
            if (!seen.add(value)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        assert containsDuplicate(new int[]{6, -2, 9, 6});
        assert !containsDuplicate(new int[]{6, -2, 9, 0});
        assert !containsDuplicate(new int[]{});
        assert !containsDuplicate(new int[]{9});
        assert containsDuplicate(new int[]{0, 0});
        assert containsDuplicate(new int[]{-7, -7, -7});
        assert !containsDuplicate(new int[]{Integer.MIN_VALUE,
                Integer.MAX_VALUE});
        assert containsDuplicate(new int[]{3, 5, Integer.MIN_VALUE,
                Integer.MIN_VALUE});
        System.out.println(containsDuplicate(new int[]{6, -2, 9, 6}));
        System.out.println("All 8 tests passed.");
    }
}
