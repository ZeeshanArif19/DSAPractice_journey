class Solution {
    public boolean isValid(int[] ranks,long time,int cars){
        int n=ranks.length;
        long totalCarsRepaired=0;
        for(int i=0;i<n;i++){
            long count=(long)Math.sqrt(time/ranks[i]);
            totalCarsRepaired+=count;
        }
        return totalCarsRepaired>=cars;
    }
    public long repairCars(int[] ranks, int cars) {
        long l=1;
        int maxel=Arrays.stream(ranks).max().getAsInt();
        long r=maxel*1L*cars*cars;
        long ans=-1;
        while(l<=r){
            long mid=l+(r-l)/2;
            if(isValid(ranks,mid,cars)){
                ans=mid;
                r=mid-1;
            }
            else l=mid+1;
        }
        return ans;
    }
}