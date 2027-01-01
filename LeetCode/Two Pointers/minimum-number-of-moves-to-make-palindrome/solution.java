class Solution {
    public int minMovesToMakePalindrome(String sb) {
        StringBuilder s=new StringBuilder(sb);
       int i=0,j=s.length()-1;
       int swap=0;
       while(i<j){
        if(s.charAt(i)==s.charAt(j)){
            i++;
            j--;
            continue;
        }
        int k=j-1;
        while(k>i && s.charAt(i)!=s.charAt(k)){
            k--;
        }
         if(k==i){
            char ch=s.charAt(i);
            s.setCharAt(i,s.charAt(i+1));
            s.setCharAt(i+1,ch);
            swap++;
            continue;
        }
        swap+=(j-k);
        String temp=s.substring(k+1,j+1);
        s.replace(k,j+1,temp+s.charAt(k));
        i++;
        j--;
       } 
       return swap;
    }
}