class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        // code here
        Deque<Integer> dq = new ArrayDeque<>();
        
        for(int num : arr){
            if(dq.isEmpty()) dq.addFirst(num);
            else if(num >= dq.peekFirst()) dq.addFirst(num);
            else dq.addLast(num);
        }
        return new ArrayList<>(dq);
    }
}
