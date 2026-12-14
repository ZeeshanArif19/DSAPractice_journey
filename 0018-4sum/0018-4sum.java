class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        int n=nums.length;
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);
        
        for(int i=0;i<n;i++){
            int first=nums[i];
            if(i>0 && nums[i]==nums[i-1]) continue;

            for(int j=i+1;j<n;j++){
                int second=nums[j];
                int l=j+1;
                int h=n-1;
                if(j>i+1 && nums[j]==nums[j-1]) continue;
                
                while(l<h){
                    long sum=(long)first+second+nums[l]+nums[h];
                    if(sum==target){
                        res.add(List.of(first,second,nums[l],nums[h]));

                        while(l<h && nums[l]==nums[l+1]) l++;
                        while(l<h && nums[h]==nums[h-1]) h--;
                    }
                    if(sum>target) h--;
                    else l++;
                }
            }
        }
        return res;
    }
}