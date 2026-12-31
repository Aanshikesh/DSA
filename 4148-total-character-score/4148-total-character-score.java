class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq = new int[26];
        for(char ch : word.toCharArray()){
            freq[ch-'a']++;
        }
        int ans = 0;
        for(int i = 0 ; i <limits.length; i++){
            int idx = (int)(chars.charAt(i) - 'a');
            if(freq[idx]<=limits[i]) ans+=freq[idx];
            else ans+=limits[i];
        }
        return ans;
    }
}