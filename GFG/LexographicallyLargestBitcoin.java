
class Solution {
    public int[] bitonicArray(int n, int l, int r) {

        if (l >= r || n < 3) return new int[]{-1};

        long ss = Math.min((long)r-1, 2L *r-l + 1-n ) ; // Important part Remember,,,,,,,

        if (ss < l) return new int[]{-1};

        int[] ans = new int[n];
        int k = 0;

        for (int i = (int)ss; i <= r; i++) ans[k++] = i;
        for (int i = r - 1; k < n; i--) ans[k++] = i;

        return ans;
    }
}
