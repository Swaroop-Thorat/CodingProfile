class Solution {
    public int countSubstrings(String s) {
        return rec(s,0);
    }
    int rec(String s,int idx){
        if(idx>=s.length()) return 0;

        int count=0;
        for(int i=idx;i<s.length();i++){
            if(palindrome(s,idx,i)) count++;
        }
        return count+rec(s,idx+1);
    }
    boolean palindrome(String s,int i,int j){
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
}