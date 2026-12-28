/*
 * Problem #3894: Traffic Signal Color
 * Difficulty: Easy
 * Submission: Try 1
 * status: Accepted
 * Language: java
 * Date: 12/27/2026, 10:21:56 PM
 * Link: https://leetcode.com/problems/traffic-signal-color/
 */

class Solution {
    public String trafficSignal(int timer) {
        if(timer > 30 && timer <= 90)
            return "Red";
        else if(timer == 30)
            return "Orange";
        else if(timer == 0)
            return "Green";
        else
            return "Invalid";
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
