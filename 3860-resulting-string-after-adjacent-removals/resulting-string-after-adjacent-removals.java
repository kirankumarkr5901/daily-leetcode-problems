class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        for(int i = 0;i<n;i++) {
            if(sb.length() == 0)
                sb.append(s.charAt(i));
            else {
                int diff = Math.abs(sb.charAt(sb.length()-1) - s.charAt(i));
                if(diff == 1 || diff == 25)
                    sb.deleteCharAt(sb.length()-1);
                else
                    sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}