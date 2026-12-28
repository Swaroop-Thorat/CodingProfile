class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] pre=new int[n];

        for(int i=0;i<n;i++){
            if(lights[i]==0) continue;
            
            int l=Math.max(0,i-lights[i]);
            int r=Math.min(n-1,i+lights[i]);


            pre[l]++;
            if(r+1<n) pre[r+1]--;
        }

        for(int i=1;i<n;i++){
            pre[i]=pre[i-1]+pre[i];
        }

        int res=0;
        for(int i=0;i<n;i++){
            if(pre[i]==0){
                res++;
                i+=2;
            }
        }
        return res;
    }
}