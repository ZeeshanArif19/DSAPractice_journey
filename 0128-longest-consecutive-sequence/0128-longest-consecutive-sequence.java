class Solution {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<n;i++){
            set.add(nums[i]);
        }

        int longestCnt=0;
        int count=0;

        for(int val:set){
            if(!set.contains(val-1)){
                int startVal=val;
                count=1;

                while(set.contains(startVal+1)){
                    startVal++;
                    count++;
                }
                longestCnt=Math.max(longestCnt,count);
            }
        }
        return longestCnt;
    }
}