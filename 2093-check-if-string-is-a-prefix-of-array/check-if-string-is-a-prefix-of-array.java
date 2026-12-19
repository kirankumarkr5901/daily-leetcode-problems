class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for(String word: words) {
            sb.append(word);
            if(sb.length() > s.length()) break;
            if(sb.length() == s.length() && s.equals(sb.toString())) return true; 
        }
        return false;
    }
}