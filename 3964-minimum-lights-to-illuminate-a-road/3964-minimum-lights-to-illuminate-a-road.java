class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int diff[] = new int[n+1];

        //create diff array
        for(int i = 0; i < n; i++) {
            if(lights[i] != 0) {
                int start = Math.max(0, i-lights[i]);
                int end = Math.min(n-1, i+lights[i]);

                diff[start]++;
                diff[end+1]--;
            }
        }
        int coverage = 0;
        int count = 0;
        int extraEnd = -1;

        for(int i=0; i<n; i++) {
            
            coverage += diff[i];

            if(coverage == 0 && i > extraEnd) {
                count++;

                extraEnd = i+2;
            }
        }
        return count;

    }
}