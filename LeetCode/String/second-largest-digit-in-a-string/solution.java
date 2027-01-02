class Solution {
    public int secondHighest(String s) {
        int[] arr=new int[10];
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                int d=s.charAt(i) - '0';
                arr[d]++;
            }
        }
        boolean second=false;
        for(int i=9;i>=0;i--){
            if(arr[i]>0 && second){
                return i;
            }
            else if(arr[i]>0){
                second=true;
            }
        }
        return -1;
    }
}