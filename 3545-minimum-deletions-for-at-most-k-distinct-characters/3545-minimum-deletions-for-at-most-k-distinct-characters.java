class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i) - 'a']++ == 0) distinct++;
        }
        int remove = distinct - k;
        if (remove <= 0) return 0;

        int[] cnt = new int[17];
        for (int f : freq) if (f > 0) cnt[f]++;

        int ans = 0;
        for (int f = 1; remove > 0; f++) {
            int take = Math.min(cnt[f], remove);
            ans += take * f;
            remove -= take;
        }
        return ans;
    }
}