class Solution {
    public String licenseKeyFormatting(String s, int k) {
        int c = 0;
        s = s.toUpperCase();
        StringBuilder sb = new StringBuilder();

        for(int i  = s.length()-1; i >=0; i--){
            char ch = s.charAt(i);

            if(ch == '-') continue;

            if(c==k){
                sb.append('-');
                c=0;
            }
            sb.append(ch);
            c++;
        }
        return sb.reverse().toString();
    }
}
