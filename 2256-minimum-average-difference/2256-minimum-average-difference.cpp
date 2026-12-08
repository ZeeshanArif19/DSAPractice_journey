class Solution {
public:
    int minimumAverageDifference(vector<int>& nums) {
        int n=nums.size();
        vector<long long> prefix(n,0);
        vector<long long> suffix(n+1,0);
        
        long long pref=0;
        for(int i=0;i<n;i++){
            pref+=nums[i];
            prefix[i]=pref;
            prefix[i]/=(i+1);
            // cout<<prefix[i]<<" ";
        }
        long long suf=0;
        // cout<<endl;
        for(int i=n-1;i>=0;i--){
            suf+=nums[i];
            suffix[i]=suf;
            suffix[i]/=(n-i);
            // cout<<suffix[i]<<" ";
        }
        
        int minavgDiff=INT_MAX;
        int minInd=-1;

        for(int i=0;i<n;i++){
            int diff=abs(prefix[i]-suffix[i+1]);
            if(minavgDiff>diff){
                minavgDiff=diff;
                minInd=i;
            }
        }
        return minInd;
    }
};