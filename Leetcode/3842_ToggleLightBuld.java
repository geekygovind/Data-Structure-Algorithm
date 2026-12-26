class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> ans = new HashSet<>();
        for(int i = 0; i < bulbs.size(); i++){
            int val = bulbs.get(i);
            if(ans.contains(val)) ans.remove(val);
            else ans.add(val);
        }
        List<Integer> aa = new ArrayList<>(ans);
        Collections.sort(aa);

        return aa;
    }
}
