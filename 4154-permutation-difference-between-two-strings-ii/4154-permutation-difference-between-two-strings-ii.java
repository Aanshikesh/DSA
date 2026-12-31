class Solution {
    public long findPermutationDifference(String s, String t) {
        int n = s.length();

        List<Integer>[] a = new ArrayList[26];
        List<Integer>[] b = new ArrayList[26];

        for (int i = 0; i < 26; i++) {
            a[i] = new ArrayList<>();
            b[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            a[s.charAt(i) - 'a'].add(i);
            b[t.charAt(i) - 'a'].add(i);
        }

        long ans = 0;

        for (int i = 0; i < 26; i++) {
            for (int j = 0; j < a[i].size(); j++) {
                ans += Math.abs(a[i].get(j) - b[i].get(j));
            }
        }

        return ans;
    }
}