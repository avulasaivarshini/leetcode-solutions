class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        // Step 1: Calculate total sum
        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        // Step 2: Initialize variables
        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int result = 0;

        // Step 3: Traverse array
        for (int i = 0; i < n; i++) {

            leftSum += nums[i];

            // Step 4: Left average
            long leftAvg = leftSum / (i + 1);

            // Step 5: Right average
            long rightAvg = 0;

            if (i != n - 1) {
                long rightSum = totalSum - leftSum;
                rightAvg = rightSum / (n - i - 1);
            }

            // Step 6: Difference
            long diff = Math.abs(leftAvg - rightAvg);

            // Step 7: Update minimum
            if (diff < minDiff) {
                minDiff = diff;
                result = i;
            }
        }

        return result;
    }
}