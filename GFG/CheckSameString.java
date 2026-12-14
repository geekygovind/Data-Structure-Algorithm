class Solution {
    public static boolean areStringsSame(String s1, String s2) {
        // code here
        int n = s1.length();
        int m = s2.length();
        int k = 0;
        if(n != m) return false;
        for(int i = 0; i < n || i < m; i++){
            if(s1.charAt(i) == s2.charAt(i)) k++;
            
            else return false;
        }
        
        if(k != m || k != n) return false;
        
        return true;
    }
}
