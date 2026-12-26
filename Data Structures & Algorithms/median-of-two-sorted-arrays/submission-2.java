class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;

        int l = n + m;
        int mid = l / 2;

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < n && j < m && k <= mid) {
            if (nums[i] < nums[j]) {
                i++;
                k++;
            } else {
                j++;
            }
            k++;
        }

        if (l % 2 == 0) {
            double x = (double) combined[mid - 1];
            double y = (double) combined[mid];

            return (x + y) / 2;
        } else {
            return combined[mid];
        }
    }

    private void weave(int[] nums1, int[] nums2, int[] combined) {
        int n = nums1.length;
        int m = nums2.length;

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < n && j < m) {
            if (nums1[i] < nums2[j]) combined[k++] = nums1[i++];
            else combined[k++] = nums2[j++];
        }

        while (i < n) combined[k++] = nums1[i++];
        while (j < m) combined[k++] = nums2[j++];
    }
}
