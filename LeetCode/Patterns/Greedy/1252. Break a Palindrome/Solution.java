
class Solution {
    public String breakPalindrome(String palindrome) {
        int len = palindrome.length();
        
        if(len == 1)
            return "";

        char arr[] = palindrome.toCharArray();
        int n = len / 2;
        for(int i = 0; i < n; i++) {
            if(arr[i] != 'a') {
                arr[i] = 'a';
                return new String(arr);
            }
        }
        arr[len - 1] = 'b';
        return new String(arr);
    }
}
