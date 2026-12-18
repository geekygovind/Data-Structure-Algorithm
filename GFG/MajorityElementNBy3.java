class Solution {
    public ArrayList<Integer> findMajority(int[] arr) {
        // code here
        int n = arr.length;
        ArrayList<Integer> ans = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        HashSet<Integer> set = new HashSet<>();
        
        for(int a : arr) map.put(a, map.getOrDefault(a, 0)+1);
        for(int a : arr){
            if(map.get(a) > n/3 && set.add(a)) ans.add(a);
        }
        Collections.sort(ans);
        return ans;
    }
}
