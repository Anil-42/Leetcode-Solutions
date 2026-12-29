class Solution {
    public long countSubarrays(int[] nums, int k) {
        long ans=0;
        HashMap<Integer,Integer> prev = new HashMap<>();
        for(int num : nums){
            HashMap<Integer,Integer> curr = new HashMap<>();
            curr.put(num,1);
            for(var entry : prev.entrySet()){
                int nextAnd = entry.getKey() & num;
                int count = entry.getValue();
                curr.put(nextAnd,curr.getOrDefault(nextAnd,0)+count);
            }
            prev = curr;

            for(var entry : curr.entrySet()){
                if(entry.getKey()==k){
                    ans+=entry.getValue();
                }
            }
        }
        return ans;
    }
}