class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        int n=s.length();
        char pre='1';
        for(int i=0;i<n;i+=1){
            char ch=s.charAt(i);
            if(ch<='z' && ch>='a'){
                sb.append(ch);
                pre=ch;
                continue;
            }
            int y=ch-'0';
            char p=(char)(pre+y);
            System.out.println(p);
            sb.append(p);
        }
        return sb.toString();
    }
}