class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: mark where each lamp's light starts and stops
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int active = 0;  // number of lamps lighting the current tile
        int dark = 0;    // length of the current dark stretch
        int answer = 0;  // new lamps needed

        // Step 2: count the lamps needed for each dark stretch
        for (int i = 0; i < n; i++) {
            active += diff[i];

            if (active == 0) {
                dark++;
            } else {
                answer += (dark + 2) / 3;
                dark = 0;
            }
        }

        // Step 3: handle dark tiles at the end of the road
        answer += (dark + 2) / 3;

        return answer;
    }
}