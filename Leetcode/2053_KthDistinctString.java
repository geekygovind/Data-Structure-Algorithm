class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> gs = new HashMap<>();

        for(String s : arr){
            gs.put(s, gs.getOrDefault(s, 0)+1);
        }

        for(String ss : arr){
            if(gs.get(ss) == 1){
                k--;
                if(k == 0) return ss;
            }
        }
        return "";
    }
}
