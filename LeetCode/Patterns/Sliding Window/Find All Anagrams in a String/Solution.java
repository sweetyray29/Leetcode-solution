class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();

        int len1 = s.length();
        int len2 = p.length();

        if (len1 < len2) return ans;

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        for (int i = 0; i < len2; i++) {
            freq1[s.charAt(i) - 'a']++;
            freq2[p.charAt(i) - 'a']++;
        }

        for (int i = 0; i <= len1 - len2; i++) {

            if (Arrays.equals(freq1, freq2)) {
                ans.add(i);
            }

            if (i < len1 - len2) {
                freq1[s.charAt(i) - 'a']--;
                freq1[s.charAt(i + len2) - 'a']++;
            }
        }

        return ans;
    }
}