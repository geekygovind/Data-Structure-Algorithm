class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> mp = new HashMap<>();

        for(char ch : s.toCharArray()) mp.put(ch, mp.getOrDefault(ch, 0)+1);
        if(mp.size() <= k) return 0;

        List<Integer> l = new ArrayList<>(mp.values());
        Collections.sort(l);

        int r = mp.size() - k;
        int gss = 0;

        for(int i = 0; i < r; i++) gss += l.get(i);

        return gss;

    }
}
