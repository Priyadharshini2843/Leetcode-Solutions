


class Solution {
    public long maximumImportance(int n, int[][] roads) {

        // Step 1: Calculate degree of each city
        int[] degree = new int[n];

        for (int[] road : roads) {
            degree[road[0]]++;
            degree[road[1]]++;
        }

        // Step 2: Sort degrees in ascending order
        Arrays.sort(degree);

        // Step 3: Calculate maximum importance
        long total = 0;

        for (int i = 0; i < n; i++) {
            total += (long) degree[i] * (i + 1);
        }

        return total;
    }
}
