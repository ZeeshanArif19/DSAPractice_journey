class Solution {
    public int subarraySum(int[] nums, int k) {
        int n=nums.length;
        HashMap<Integer,Integer> mpp=new HashMap<>();
        mpp.put(0,1);
        int presum=0;
        int count=0;
        
        for(int i=0;i<n;i++){
            presum+=nums[i];
            int diff=presum-k;
            if(mpp.containsKey(diff))
                count+=mpp.get(diff);
        
            mpp.put(presum,mpp.getOrDefault(presum,0)+1);
        }
        return count;
    }
}