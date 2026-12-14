class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        HashMap<Integer,Integer> mpp=new HashMap<>();
        for(int i=0;i<n;i++){
            int el=nums[i];
            mpp.put(el,mpp.getOrDefault(el,0)+1);
            if(mpp.containsKey(el) && mpp.get(el)>n/2){
                return el;
            }
        }
        return -1;
    }
}