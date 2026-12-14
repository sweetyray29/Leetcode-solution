class Solution {
    public List<String> commonChars(String[] words) {
        List<String> ans = new ArrayList<>();

        int[] freq = new int[26];

        Arrays.fill(freq, 1000);

        for(String word : words) {
            int[] temp = new int[26];

            for(int i = 0; i < word.length(); i++) {
                temp[word.charAt(i) - 'a']++;
            }

            for(int i = 0; i < 26; i++) {
                freq[i] = Math.min(freq[i], temp[i]);
            }
        }

        for(int i = 0; i < 26; i++) {
            while(freq[i] > 0) {
                ans.add("" + (char)(i + 'a'));
                freq[i]--;
            }
        }

        return ans;
    }
}