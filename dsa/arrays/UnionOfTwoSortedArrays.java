import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Union of Two Sorted Arrays
 * Return all distinct elements present in either array, in ascending order.
 *
 * Approach: Two-pointer merge — O(m+n) time, O(m+n) space.
 */
class UnionOfTwoSortedArrays {

    public int[] unionArray(int[] nums1, int[] nums2) {
        List<Integer> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < nums1.length && j < nums2.length) {
            int val;
            if (nums1[i] < nums2[j]) {
                val = nums1[i++];
            } else if (nums1[i] > nums2[j]) {
                val = nums2[j++];
            } else {
                // Both equal — add once, advance both pointers
                val = nums1[i++];
                j++;
            }
            addIfNew(result, val);
        }

        // Drain whichever array still has elements
        while (i < nums1.length) addIfNew(result, nums1[i++]);
        while (j < nums2.length) addIfNew(result, nums2[j++]);

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    // Only append val if it differs from the last element already in the list.
    // This handles duplicates within a single array (e.g. [3,4,4,4]).
    private void addIfNew(List<Integer> list, int val) {
        if (list.isEmpty() || list.get(list.size() - 1) != val) {
            list.add(val);
        }
    }

    // ------------------------------------------------------------------
    // Manual tests
    // ------------------------------------------------------------------
    public static void main(String[] args) {
        UnionOfTwoSortedArrays sol = new UnionOfTwoSortedArrays();

        // Example 1 → [1, 2, 3, 4, 5, 7]
        print(sol.unionArray(new int[]{1, 2, 3, 4, 5}, new int[]{1, 2, 7}));

        // Example 2 → [1, 3, 4, 5, 6, 7, 8, 9]
        print(sol.unionArray(new int[]{3, 4, 6, 7, 9}, new int[]{1, 5, 7, 8, 8}));

        // "Now your turn" case → [3, 4, 6, 7]
        print(sol.unionArray(new int[]{3, 4, 4, 4}, new int[]{6, 7}));

        // Edge: second array empty → first array unchanged
        print(sol.unionArray(new int[]{1, 2, 3}, new int[]{}));

        // Edge: all same value across both arrays → [5]
        print(sol.unionArray(new int[]{5, 5, 5}, new int[]{5, 5}));

        // Edge: negative numbers → [-5, -4, -3, -2, -1, 0]
        print(sol.unionArray(new int[]{-5, -3, -1}, new int[]{-4, -2, 0}));

        // Edge: non-overlapping arrays → simple concatenation
        print(sol.unionArray(new int[]{1, 2, 3}, new int[]{4, 5, 6}));
    }

    private static void print(int[] arr) {
        StringBuilder sb = new StringBuilder("[");
        for (int k = 0; k < arr.length; k++) {
            if (k > 0) sb.append(", ");
            sb.append(arr[k]);
        }
        System.out.println(sb.append("]"));
    }
}
