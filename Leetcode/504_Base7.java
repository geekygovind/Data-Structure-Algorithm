class Solution {
    public String convertToBase7(int num) {
        if(num == 0) return "0";
        boolean isn = num < 0;
        num = Math.abs(num);
        StringBuilder sb = new StringBuilder();

        while(num > 0){
            int digit = num % 7;
            sb.append(digit);
            num /= 7;
        }

        if(isn) sb.append("-");

        return sb.reverse().toString();
    }
}
