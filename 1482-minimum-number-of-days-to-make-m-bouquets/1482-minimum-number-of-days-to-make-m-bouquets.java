class Solution {
    public boolean isValid(int[] bloomDay,int mid,int m,int k){
        int n=bloomDay.length;
        int bouqCnt=0;
        int flowerCnt=0;
        for(int i=0;i<n;i++){
            if(bloomDay[i]<=mid){
                flowerCnt++;
                if(flowerCnt==k){
                    bouqCnt++;
                    flowerCnt=0;
                } 
            }
            else flowerCnt=0;
        }
        return bouqCnt>=m;
    }
    public int minDays(int[] bloomDay, int m, int k) {
        int l=Arrays.stream(bloomDay).min().getAsInt();
        int r=Arrays.stream(bloomDay).max().getAsInt();
        int ans=-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(isValid(bloomDay,mid,m,k)){
                ans=mid;
                r=mid-1;
            }
            else l=mid+1;
        }
        return ans;
    }
}