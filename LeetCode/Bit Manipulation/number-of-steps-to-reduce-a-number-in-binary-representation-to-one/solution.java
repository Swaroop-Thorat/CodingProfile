class Solution {
    public int numSteps(String s) {
       int count=0;
       StringBuilder sb=new StringBuilder(s);
       while(sb.length()>1){
        if(sb.length()==1 && sb.charAt(0)=='0') break;
        if(sb.charAt(sb.length()-1)=='0'){
            sb.deleteCharAt(sb.length()-1);
        }
        else{
            sb=divide(sb);
        }
        count++;
       }
       return count;
    }
    StringBuilder divide(StringBuilder s){
        int i=s.length()-1;
        while(i>=0){
            if(s.charAt(i)=='1'){
                s.setCharAt(i,'0');
            }
            else{
                s.setCharAt(i,'1');
                break;
            }
            i--;
        }
        if(s.charAt(0)=='0'){
            s.insert(0,'1');
        }
        return s;
    }
}