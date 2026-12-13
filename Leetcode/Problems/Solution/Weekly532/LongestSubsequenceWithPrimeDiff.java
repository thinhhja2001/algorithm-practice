package Weekly532;

import java.util.Arrays;

public class LongestSubsequenceWithPrimeDiff {

  public static int longestGoodSubsequence(int[] nums) {
    boolean[] isPrime = new boolean[nums.length + 1];

    Arrays.fill(isPrime, true);

    isPrime[0]=false;
    isPrime[1]=false;

    for (int i = 2; i <= nums.length; i++) {
      for (int j = 2; j * i <= nums.length; j++) {
        isPrime[j*i] = false;
      }
    }

    int[] longestSubsequence = new int[nums.length];
    longestSubsequence[0] = 1;

    for (int i = 1; i < longestSubsequence.length; i++) {
      for (int j = 0; i - j >= 0; j++) {
        if (isPrime[i - j]) {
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
    int[] nums = new int[]{12, 5, 10, 13, 15, 6};
    System.out.println(longestGoodSubsequence(nums));
  }
}
