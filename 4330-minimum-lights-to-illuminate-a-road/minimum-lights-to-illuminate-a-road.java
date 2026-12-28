class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        boolean[] on = new boolean[n];
        int value = 0;
        for(int i = 0;i<n;i++) {
            value = Math.max(value, lights[i] > 0 ? lights[i]+1 : 0);
            if(value > 0) {
                on[i] = true;
                value--;
            }
        }
        value = 0;
        for(int i = n-1;i >= 0;i--) {
            value = Math.max(value, lights[i] > 0 ? lights[i]+1 : 0);
            if(value > 0) {
                on[i] = true;
                value--;
            }
        }

        int needed = 0;
        for(int i = 0;i<n;i++) {
            if(!on[i]) {
                needed++;
                int spot = i + 1 < n ? i + 1 : i;
                on[spot] = true;
                if(spot < n-1)
                    on[spot+1] = true;
                if(spot > 0)
                    on[spot-1] = true;
            }
        }
        return needed;
    }
}