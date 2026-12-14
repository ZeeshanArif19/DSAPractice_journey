class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int posInd=0;
        int negInd=1;
        int res[]=new int[n];
        
        for(int i=0;i<n;i++){
            int el=nums[i];
            if(el>0){
                res[posInd]=el;
                posInd+=2;
            }
            else{
                res[negInd]=el;
                negInd+=2;
            }
        }
        return res;
    }
}