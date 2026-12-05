class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        long sum=0;
        for(int i=0;i<nums.length;i++) sum+=nums[i];
        if(sum==k) return new int[]{};
        
        Arrays.sort(nums);
        long currSum=0;
        List<Integer> list=new ArrayList<>();
        Set<Integer> set=new HashSet<>();
        
        for(int i=nums.length-1;i>=0;i--){
            if(currSum+nums[i]==k) continue;
            else{
                list.add(nums[i]);
                currSum+=nums[i];
                set.add(i);
            }
        }
        for(int i=0;i<nums.length;i++){
            if(!set.contains(i)) list.add(nums[i]);
        }

        sum=0;
        int bug=-1;

        for(int i=0;i<nums.length;i++){
            sum+=list.get(i);
            if(sum==k){
                bug=i;
                break;
            }
        }

        if(bug!=-1){
            if(list.get(list.size()-1)>list.get(bug)){
                Collections.swap(list,bug,list.size()-1);
            }
            else{
                int change=-1;
                for(int i=0;i<bug;i++){
                    if(list.get(i)>list.get(bug)){
                        change=i;
                        break;
                    }
                }
                if(change==-1) return new int[]{};

                Collections.swap(list,bug+1,change);
            }
        }

        int[] res=new int[nums.length];

        for(int i=0;i<nums.length;i++){
            res[i]=list.get(i);
        }
        return res;
    }
}