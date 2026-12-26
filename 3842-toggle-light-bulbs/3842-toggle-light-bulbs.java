class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] light = new boolean[100];
        for(int bulb : bulbs){
            if(light[bulb-1])
                light[bulb-1] = false;
            else
                light[bulb-1] = true;
        }
        List<Integer> ans = new ArrayList<>();
        for(int i = 0; i<100; i++){
            if(light[i])
                ans.add(i+1);
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna