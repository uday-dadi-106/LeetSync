class Solution {
    public String resultingString(String s) {
        StringBuffer s1=new StringBuffer();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(s1.length()>0){
                char top=s1.charAt(s1.length()-1);
                if((Math.abs(ch-top)==1)||(ch=='z'&&top=='a')||(ch=='a'&&top=='z')){
                    s1.setLength(s1.length()-1);
                    continue;
                }
            }
            s1.append(ch);
        }
        return  s1.toString();
    }
}