class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(sb.length()==0){
                sb.append(s.charAt(i));
                continue;
            }
            int c1=sb.charAt(sb.length()-1) - 'a';
            
            int c2=s.charAt(i) - 'a';
            
          
            if(Math.abs(c1-c2)==1 || Math.abs(c1-c2)==25){
                sb.deleteCharAt(sb.length()-1);
            }
            else{
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}