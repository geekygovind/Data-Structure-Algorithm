class Solution {
    public int[] countBits(int n) {
        int[] ans = new int[n+1];
        int s = 1;

        for(int i =1; i <= n; i++){
            if(s*2 == i) s = i;

            ans[i] = ans[i-s] + 1;
        }
        return ans;
    }
}
