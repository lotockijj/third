package leetcode.two;

public class Solution88 {

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int j = m - 1;
        int k = n - 1;
        for (int i = nums1.length - 1; i >= 0; i--) {
            if (j > -1 && k > -1 && nums1[j] < nums2[k]) {
                nums1[i] = nums2[k];
                k--;
            } else if (j > -1 && k > -1 && nums1[j] >= nums2[k]) {
                nums1[i] = nums1[j];
                j--;
            } else if (j > -1) {
                nums1[i] = nums1[j];
                j--;
            } else if (k > -1) {
                nums1[i] = nums2[k];
                k--;
            }
        }
    }

}
