package Weekly532;

import java.util.Arrays;

public class LongestSubsequenceWithPrimeDiff2 {

  public static int longestGoodSubsequence(int[] nums) {
    int maxVal = Arrays.stream(nums).max().getAsInt();
    boolean[] isPrime = new boolean[maxVal + 1];

    Arrays.fill(isPrime, true);

    isPrime[0] = false;
    isPrime[1] = false;

    for (int i = 2; i <= maxVal; i++) {
      for (int j = 2; j * i <= maxVal; j++) {
        isPrime[j * i] = false;
      }
    }

    int[] longestSubsequence = new int[nums.length];
    Arrays.fill(longestSubsequence, 1);

    for (int i = 1; i < longestSubsequence.length; i++) {
      for (int j = 0; i - j >= 0; j++) {
        if (isPrime[Math.abs(nums[i] - nums[j])]) {
          longestSubsequence[i] = Math.max(longestSubsequence[i], longestSubsequence[j] + 1);
        }
      }
    }

    int max = longestSubsequence[0];
    for (int val : longestSubsequence) {
      max = Math.max(max, val);
    }
    return max;
  }

  public static void main(String[] args) {
    int[] nums = {4, 5, 3};
    System.out.println(longestGoodSubsequence(nums));
  }
}
