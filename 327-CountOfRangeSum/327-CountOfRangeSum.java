// Last updated: 28/11/2026, 20:07:23
class Solution {

    public int countRangeSum(int[] nums, int lower, int upper) {

        long[] prefix = new long[nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        return mergeSort(prefix, 0, prefix.length - 1, lower, upper);
    }

    public int mergeSort(long[] prefix, int left, int right,
                         int lower, int upper) {

        if (left >= right) {
            return 0;
        }

        int mid = left + (right - left) / 2;

        int count = 0;

        count += mergeSort(prefix, left, mid, lower, upper);
        count += mergeSort(prefix, mid + 1, right, lower, upper);

        int low = mid + 1;
        int high = mid + 1;

        for (int i = left; i <= mid; i++) {

            while (low <= right &&
                   prefix[low] - prefix[i] < lower) {
                low++;
            }

            while (high <= right &&
                   prefix[high] - prefix[i] <= upper) {
                high++;
            }

            count += high - low;
        }

        long[] temp = new long[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= right) {

            if (prefix[i] <= prefix[j]) {
                temp[k] = prefix[i];
                i++;
            } else {
                temp[k] = prefix[j];
                j++;
            }

            k++;
        }

        while (i <= mid) {
            temp[k] = prefix[i];
            i++;
            k++;
        }

        while (j <= right) {
            temp[k] = prefix[j];
            j++;
            k++;
        }

        for (i = 0; i < temp.length; i++) {
            prefix[left + i] = temp[i];
        }

        return count;
    }
}