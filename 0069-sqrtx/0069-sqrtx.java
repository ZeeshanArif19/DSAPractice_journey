class Solution {
    public int mySqrt(int x) {
        //Find the largest integer m such that m^2 <= x.
        if(x<2) return x;
        int l=1;
        int r=x/2;
        while(l<=r){
            int mid=l+(r-l)/2;
            long square=(long)mid*mid;

            if(square==x) return mid;
            else if(square>x) r=mid-1;
            else l=mid+1;
        }
        return r;
    }
}