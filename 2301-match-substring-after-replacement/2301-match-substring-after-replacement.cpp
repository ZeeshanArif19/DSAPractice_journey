class Solution {
public:
    bool matchReplacement(string s, string sub, vector<vector<char>>& mappings) {
        int n=s.size();
        int m=sub.size();
        vector<vector<bool>> allowed(128,vector<bool>(128,false));
        for(int i=0;i<mappings.size();i++){
            allowed[mappings[i][0]][mappings[i][1]]=true;
        }
        
        for(int i=0;i<=n-m;i++){
            bool flag=true;

            for(int j=0;j<m;j++){
                char s_char=s[i+j];
                char sub_char=sub[j];

                if(s_char!=sub_char){
                    if(!allowed[sub_char][s_char]){
                        flag=false;
                        break;
                    }
                }
            }
            if(flag==true) return true;
        }
        return false;
    }
};