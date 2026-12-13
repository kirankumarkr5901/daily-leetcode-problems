class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        int n = s.length();
        for(int i = 1;i<n;i+=2) {
            int digit = s.charAt(i) - '0';
            char letter = s.charAt(i-1);
            sb.setCharAt(i, (char)(letter+digit));
        }
        return sb.toString();
    }
}