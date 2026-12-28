
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Mark coverage of existing lights
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n, i + v + 1);

                diff[l]++;
                diff[r]--;
            }
        }

        // Step 2: Add sentinel
        diff[n]++;

        // Step 3: Count additional lights
        int covered = 0;
        int len = 0;
        int ans = 0;

        for (int i = 0; i <= n; i++) {
            covered += diff[i];

            if (covered > 0) {
                ans += (len + 2) / 3;
                len = 0;
            } else {
                len++;
            }
        }

        return ans;
    }
}
