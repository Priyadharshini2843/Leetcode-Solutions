
class Solution {

    public boolean isSimilar(String a, String b) {
        int diff = 0;

        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) {
                diff++;
            }
        }

        return diff == 0 || diff == 2;
    }

    public int numSimilarGroups(String[] strs) {

        int n = strs.length;
        boolean[] visited = new boolean[n];

        int groups = 0;

        for (int i = 0; i < n; i++) {

            if (!visited[i]) {

                groups++;

                Queue<Integer> q = new LinkedList<>();
                q.add(i);
                visited[i] = true;

                while (!q.isEmpty()) {

                    int curr = q.poll();

                    for (int j = 0; j < n; j++) {

                        if (!visited[j] &&
                            isSimilar(strs[curr], strs[j])) {

                            visited[j] = true;
                            q.add(j);
                        }
                    }
                }
            }
        }

        return groups;
    }
}
