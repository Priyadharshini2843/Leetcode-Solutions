
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark illumination ranges using difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int count = 0;
        int active = 0;

        // Greedily install bulbs wherever visibility is missing
        for (int i = 0; i < n; i++) {
            active += diff[i];

            if (active == 0) {
                count++;

                // Additional bulb covers i, i+1, and i+2
                // (place it at i+1 when possible)
                int r = Math.min(n - 1, i + 2);

                diff[i]++;
                diff[r + 1]--;

                active++;
            }
        }

        return count;
    }
}
