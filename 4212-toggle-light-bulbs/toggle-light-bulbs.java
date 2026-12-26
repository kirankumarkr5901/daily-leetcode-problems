class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] lights = new boolean[101];

        for(int bulb: bulbs) {
            lights[bulb] = !lights[bulb];
        }

        List<Integer> ans = new ArrayList();
        for(int i = 1;i<101;i++) {
            if(lights[i])
                ans.add(i);
        }
        return ans;
    }
}