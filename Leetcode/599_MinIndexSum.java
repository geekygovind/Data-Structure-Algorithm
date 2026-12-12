class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        Map<String, Integer> ans = new HashMap<>();

        for(int i  =0 ; i < list1.length; i++){
            ans.put(list1[i], i);
        }

        int minsum =Integer.MAX_VALUE;
        List<String> r =  new ArrayList<>();

        for(int j= 0; j < list2.length; j++){
            if(j > minsum) break;
            if(ans.containsKey(list2[j])){
                int csum = ans.get(list2[j]) + j;
                if(csum < minsum){
                    minsum = csum;
                    r.clear();
                    r.add(list2[j]);
                }
                else if(csum == minsum) r.add(list2[j]);
            }
        }
        return r.toArray(new String[0]);
    }
}
