class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        if(n <= k) return 0;
        int[] counts = new int[26];
        int unique = 0;
        for(char c: s.toCharArray()) {
            if(counts[c-'a'] == 0)
                unique++;
            counts[c-'a']++;
        }
        int deletion = 0;
        int runner = 1;
        while(unique > k && runner <= 16) {
            while(true) {
                boolean deletionDone = false;
                for(int i = 0;i<26;i++) {
                    if(counts[i] == runner) {
                        deletionDone = true;
                        deletion += counts[i];
                        counts[i] = 0;
                        unique--;
                        break;
                    }
                }
                if(deletionDone) break;
                runner++;
            }
        }
        return deletion;
    }
}