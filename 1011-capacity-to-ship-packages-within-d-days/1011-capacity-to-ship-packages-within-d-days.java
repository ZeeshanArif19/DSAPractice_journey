class Solution {
    boolean isValid(int[] weights,int capacity,int days){
        int n=weights.length;
        int dayCnt=1;
        int sum=0;
        for(int i=0;i<n;i++){
            if(sum+weights[i]<=capacity){
                sum+=weights[i];
            }
            else{
                sum=weights[i];
                dayCnt++;
            }
        }
        return dayCnt<=days;
    }
    public int shipWithinDays(int[] weights, int days) {
        int l=Arrays.stream(weights).max().getAsInt();
        int r=Arrays.stream(weights).sum();
        int ans=-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(isValid(weights,mid,days)){
                ans=mid;
                r=mid-1;
            }
            else l=mid+1;
        }
        return ans;
    }
}