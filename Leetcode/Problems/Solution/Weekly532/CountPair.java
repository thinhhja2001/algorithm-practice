package Weekly532;

import java.util.HashMap;
import java.util.Map;

public class CountPair {

  public static int toDigitSum(int num) {
    int sum = 0;
    while (num != 0) {
      sum += num % 10;
      num /= 10;
    }
    return sum;
  }

  public static long countPairs(int[] nums, int d) {
    int[] digitSum = new int[nums.length];

    Map<Integer, Integer> maxMap = new HashMap<>();

    for (int i = 0; i < nums.length; i++) {
      digitSum[i] = toDigitSum(nums[i]);
      maxMap.put(digitSum[i], maxMap.getOrDefault(digitSum[i], 0) + 1);
    }
    long result = 0L;

    Map<Integer, Integer> currentMap = new HashMap<>();
    for (int i = 0; i <= d - 1; i++) {
      int currentDigitSum = toDigitSum(nums[i]);
      currentMap.put(currentDigitSum, currentMap.getOrDefault(currentDigitSum, 0) + 1);
    }

    result += maxMap.get(toDigitSum(nums[0])) - currentMap.get(toDigitSum(nums[0]));

    for (int i = d; i < nums.length; i++) {
      int currentDigitSum = toDigitSum(nums[i - d + 1]);
      currentMap.put(toDigitSum(nums[i]), currentMap.getOrDefault(toDigitSum(nums[i]), 0) + 1);
      if (maxMap.get(currentDigitSum) - currentMap.get(currentDigitSum) < 0) {
        System.out.println();
      }
      result += maxMap.get(currentDigitSum) - currentMap.get(currentDigitSum);
    }

    return result;
  }

  public static void main(String[] args) {
    int[] nums = new int[]{13, 23, 5, 31};
    int d = 2;
    System.out.println(countPairs(nums, d));
  }
}
