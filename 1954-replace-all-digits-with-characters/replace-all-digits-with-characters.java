class Solution {
    public String replaceDigits(String s) {
        String  s1="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch-'0'>=0&&ch-'0'<=9){
               s1=s1+(char)(s.charAt(i-1)+ch-'0');
            }else{
                s1=s1+ch;
            }
        }
        return s1;
    }
}