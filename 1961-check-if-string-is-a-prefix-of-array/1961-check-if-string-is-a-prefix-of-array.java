class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String sb="";
        for(String x:words){
            sb+=x;
            if(sb.equals(s)) return true;
        }
        return false;
    }
}