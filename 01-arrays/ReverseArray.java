import java.util.Arrays;

public class ReverseArray {
    static void reverse(int[] a) {
        int left = 0, right = a.length - 1;

        while (left < right) {
            int temp = a[left];
            a[left] = a[right];
            a[right] = temp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] a = {1,2,3,4,5};
        reverse(a);
        assert Arrays.equals(a, new int[]{5,4,3,2,1});

        int[] b = {1,2};
        reverse(b);
        assert Arrays.equals(b, new int[]{2,1});
        reverse(new int[]{});
        System.out.println(Arrays.toString(a));
    }
}
