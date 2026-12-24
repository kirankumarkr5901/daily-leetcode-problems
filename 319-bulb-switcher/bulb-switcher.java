class Solution {
    public int bulbSwitch(int n) {
        if (n < 1) return n;

        int iter = 1;
        while((iter * iter) <= n) {
            iter++;
        }
        return iter-1;
    }
}