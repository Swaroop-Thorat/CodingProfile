class Solution {
    class Pair{
        int d;
        int s;
        Pair(int d,int s){
            this.d=d;
            this.s=s;
        }
    }
    public int carFleet(int target, int[] position, int[] speed) {
        PriorityQueue<Pair> q=new PriorityQueue<>((a,b)->Integer.compare(b.d,a.d));

        int res=0;
        double max=0;
        for(int i=0;i<position.length;i++){
            Pair p=new Pair(position[i],speed[i]);
            q.offer(p);
        }
        while(!q.isEmpty()){
            Pair p=q.poll();
            double time=(double)(target-p.d)/p.s;
            if(time>max){
                res++;
                max=time;
            }
        }
        return res;
    }
}