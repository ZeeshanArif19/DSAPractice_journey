class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n=intervals.length;
        Arrays.sort(intervals, (a,b)-> Integer.compare(a[1],b[1]));
        
        int res=0;
        int prev_end=intervals[0][1];
        
        for(int i=1;i<n;i++){
            if(intervals[i][0]<prev_end){
                res++;
            }
            else{
                prev_end=intervals[i][1];
            }
        }
        return res;
    }
}