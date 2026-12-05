class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int time=0;
        numChildren++;
        while(numChildren>0){
            int rem=0;
            if(numAdults<4){
                rem=4-numAdults;
                numAdults=0;
            }
            else{
                numAdults-=4;
            }
            int child=8+rem;
            if(numChildren<=child) return time;
            time+=5;
            numChildren-=child;
        }
        return time;
    }
}