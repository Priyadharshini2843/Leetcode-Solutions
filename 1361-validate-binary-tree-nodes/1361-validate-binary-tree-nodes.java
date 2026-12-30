
class Solution {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {

        int[] indegree = new int[n];

        // Step 1: Calculate indegree of every node
        for (int i = 0; i < n; i++) {

            if (leftChild[i] != -1) {
                indegree[leftChild[i]]++;
            }

            if (rightChild[i] != -1) {
                indegree[rightChild[i]]++;
            }
        }

        // Step 2: Find exactly one root
        int root = -1;

        for (int i = 0; i < n; i++) {

            if (indegree[i] == 0) {
                if (root != -1) {
                    return false; // More than one root
                }

                root = i;
            } 
            else if (indegree[i] > 1) {
                return false; // Multiple parents
            }
        }

        // No root found
        if (root == -1) {
            return false;
        }

        // Step 3: BFS traversal
        boolean[] visited = new boolean[n];
        int[] queue = new int[n];

        int front = 0;
        int rear = 0;

        queue[rear++] = root;
        visited[root] = true;

        int count = 0;

        while (front < rear) {

            int node = queue[front++];
            count++;

            int left = leftChild[node];
            int right = rightChild[node];

            if (left != -1) {
                if (visited[left]) {
                    return false;
                }

                visited[left] = true;
                queue[rear++] = left;
            }

            if (right != -1) {
                if (visited[right]) {
                    return false;
                }

                visited[right] = true;
                queue[rear++] = right;
            }
        }

        // Step 4: Check whether all nodes are visited
        return count == n;
    }
}