class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int len1=nums1.length;
        int len2=nums2.length;
        if(len1>len2) return findMedianSortedArrays(nums2,nums1); //to kep the search space minimum and to avod out of bounds

        int l=0;
        int r=len1;

        while(l<=r){
            int part1=(l+r)/2;  //total no of elements in left half of nums1
            int part2=(len1+len2+1)/2 -part1;//total no of elements in left half of nums2
            
            int maxLeft1=(part1==0)?Integer.MIN_VALUE:nums1[part1-1];
            int minRight1=(part1==len1)?Integer.MAX_VALUE:nums1[part1];
            int maxLeft2=(part2==0)?Integer.MIN_VALUE:nums2[part2-1];
            int minRight2=(part2==len2)?Integer.MAX_VALUE:nums2[part2];

            if(maxLeft1<=minRight2 && maxLeft2<=minRight1){ //When both hold, every element on the combined left side is <= every element on the combined right side, so the median sits right at that boundary.
                if((len1+len2)%2==0){
                    return (Math.max(maxLeft1,maxLeft2)+Math.min(minRight1,minRight2))/2.0;
                }
                else{
                    return (double) Math.max(maxLeft1,maxLeft2);
                }
            }
            else if(maxLeft1 > minRight2){
                r=part1-1;
            }
            else{
                l=part1+1;
            }
        }
        return 0.0;
    }
}