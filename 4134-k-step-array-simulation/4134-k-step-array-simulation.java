class Solution {
    public int[] simulateArray(int[] nums1, int k) {
        int n = nums1.length;

        for (int i = 0; i < k; i++) {
            int[] nums = nums1.clone();

            for (int j = 0; j < n; j++) {
                boolean inc = j > 0 && nums1[j] > nums1[j - 1];
                boolean dec = j < n - 1 && nums1[j] <= nums1[j + 1];

                if (inc && !dec) nums[j]++;
                else if (!inc && dec) nums[j]--;
            }

            nums1 = nums;
        }

        return nums1;
    }
}