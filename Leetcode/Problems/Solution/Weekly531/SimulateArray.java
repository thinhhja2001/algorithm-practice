package Weekly531;

import java.util.Arrays;

public class SimulateArray {

  public static int[] simulateArray(int[] nums, int k) {
    int n = nums.length;

    for (int step = 0; step < k; step++) {
      int[] updated = Arrays.copyOf(nums, n);
      for (int i = 0; i < n; i++) {

        if (i > 0 && nums[i] > nums[i - 1]) {
          updated[i]++;
        }
        if (i < n - 1 && nums[i] <= nums[i + 1]) {
          updated[i]--;
        }
      }
      nums = Arrays.copyOf(updated, n);
    }
    return nums;
  }

  public static void main(String[] args) {
    int[] nums = {1, 1, 2, 2};
    System.out.println(Arrays.toString(simulateArray(nums, 2)));
  }
}
