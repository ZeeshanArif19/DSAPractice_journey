class Solution {
    public boolean isValid(int[] piles,int mid,int h){
        int n=piles.length;
        int hourCnt=0;
        for(int i=0;i<n;i++){
            hourCnt+=Math.ceil((double)piles[i]/mid);
        }
        return hourCnt<=h;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int l=1;
        int r=Arrays.stream(piles).max().getAsInt();
        int ans=-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(isValid(piles,mid,h)){
                ans=mid;
                r=mid-1;
            }
            else l=mid+1;
        }
        return ans;
    }
}