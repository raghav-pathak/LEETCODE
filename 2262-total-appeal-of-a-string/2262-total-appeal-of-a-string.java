import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1);

        long total = 0;
        long currentEndingAppeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            currentEndingAppeal += (i - lastPos[idx]);
            total += currentEndingAppeal;
            lastPos[idx] = i;
        }

        return total;
    }
}