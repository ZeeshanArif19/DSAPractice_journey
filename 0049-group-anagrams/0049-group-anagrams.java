class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int n=strs.length;
        HashMap<String,ArrayList<String>> mpp=new HashMap<>();

        for(int i=0;i<n;i++){
            String word=strs[i];

            char[] ch=word.toCharArray();
            Arrays.sort(ch);
            String sortedWord=new String(ch);

            mpp.computeIfAbsent(sortedWord,k-> new ArrayList<>()).add(strs[i]);
        }

        return new ArrayList<>(mpp.values());
    }
}