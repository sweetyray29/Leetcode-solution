class Solution {
    public String shiftingLetters(String s, int[][] shifts) {

        int n = s.length();
        int arr[] = new int[n + 1];

        for (int[] x : shifts) {
            int start = x[0];
            int end = x[1];
            int dir = x[2];

            int val = (dir == 1) ? 1 : -1;

            arr[start] += val;
            arr[end + 1] -= val;
        }

        StringBuilder sb = new StringBuilder();
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += arr[i];

            int ch = (s.charAt(i) - 'a' + sum + 26) % 26;
            sb.append((char)('a' + ch));
        }

        return sb.toString();
    }
}