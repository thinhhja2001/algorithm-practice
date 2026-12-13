package Weekly531;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class MinStepToTarget {

  static Map<Integer, int[]> directionMapper = new HashMap<>();

  static {
    directionMapper.put(0, new int[]{0, -1});
    directionMapper.put(1, new int[]{1, 0});
    directionMapper.put(2, new int[]{0, 1});
    directionMapper.put(3, new int[]{-1, 0});
  }


  public static boolean isOutsideOfGrid(int[] position, int m, int n) {
    int i = position[0];
    int j = position[1];
    return i < 0 || i >= m || j < 0
        || j >= n;
  }


  public static int minStepsToTarget(int[][] grid, int[] target) {
    int m = grid.length;
    int n = grid[0].length;

    int[][] result = new int[m][n];

    result[target[0]][target[1]] = 0;
    Set<String> visited = new HashSet<>();
    Queue<int[]> queue = new LinkedList<>();
    queue.add(target);
    while (!queue.isEmpty()) {
      int[] current = queue.poll();
      int i = current[0];
      int j = current[1];
      String binaryString = String.format("%4s", Integer.toBinaryString(grid[i][j])).replace(' ', '0');
      for (int index = 0; index < binaryString.length(); index++) {
        if (binaryString.charAt(index) == '0') {
          continue;
        }
        int[] direction = directionMapper.get(index);
        int[] nextPosition = new int[]{i + direction[0], j + direction[1]};
        int k = nextPosition[0];
        int l = nextPosition[1];
        if (visited.contains(k + "," + l)) {
          continue;
        }
        if (isOutsideOfGrid(nextPosition, m, n)) {
          return result[i][j] + 1;
        } else {
          visited.add(k + "," + l);
          queue.add(new int[]{k, l});
          result[k][l] = result[i][j] + 1;
        }
      }
    }

    return -1;
  }

  public static void main(String[] args) {
    int[][] grid = new int[][]{{3, 12, 0}, {0, 3, 8}};
    int[] target = new int[]{1, 2};
    System.out.println(minStepsToTarget(grid, target));
  }
}
