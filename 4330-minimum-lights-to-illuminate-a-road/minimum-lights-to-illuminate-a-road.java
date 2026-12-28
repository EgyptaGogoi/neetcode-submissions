class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Step 1: Mark existing bulb intervals using difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        // Step 2: Calculate which positions are already covered
        boolean[] covered = new boolean[n];
        int active = 0;

        for (int i = 0; i < n; i++) {
            active += diff[i];
            covered[i] = active > 0;
        }

        // Step 3: Greedy placement
        int count = 0;
        int i = 0;

        while (i < n) {
            if (covered[i]) {
                i++;
                continue;
            }

            // Place bulb as far right as possible
            int pos = Math.min(i + 1, n - 1);

            count++;

            // Mark its illuminated positions
            for (int j = Math.max(0, pos - 1);
                 j <= Math.min(n - 1, pos + 1); j++) {
                covered[j] = true;
            }

            i++;
        }

        return count;
    }
}