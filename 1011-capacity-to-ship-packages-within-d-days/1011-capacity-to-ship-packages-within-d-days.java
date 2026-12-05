class Solution {
    // Can we ship everything within 'days' using ship capacity = mid?
    private boolean isPossible(int[] weights, int days, int mid) {
        int ships = 1, load = 0;
        for (int i = 0; i < weights.length; i++) {
            if (load + weights[i] <= mid) {
                load += weights[i];        // fit in current ship
            } else {
                ships++;                   // start a new ship
                load = weights[i];
            }
        }
        return ships <= days;
    }

    public int shipWithinDays(int[] weights, int days) {
        int low = 0, high = 0;
        for (int i = 0; i < weights.length; i++) {
            low = Math.max(low, weights[i]);// heaviest package
            high += weights[i];  // total weight
        }

        int ans = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (isPossible(weights, days, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }
}