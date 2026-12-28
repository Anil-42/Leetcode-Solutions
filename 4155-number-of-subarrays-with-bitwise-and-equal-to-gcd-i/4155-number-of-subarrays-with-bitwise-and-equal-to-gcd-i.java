class Solution {
    int gcd(int a, int b){
        while(b!=0){
            int temp = b;
            b = a%b;
            a=temp;
        }
        return a;
    }
    public long countSubarrays(int[] nums) {
        HashMap<List<Integer>,Integer> prev = new HashMap<>();
        long ans=0;
        for(int num :  nums){
            HashMap<List<Integer>, Integer> curr = new HashMap<>();
            curr.put(List.of(num,num),1);

            for(var entry : prev.entrySet()){
                List<Integer> p = entry.getKey();
                int count = entry.getValue();
                int nextGcd = gcd(p.get(0),num);
                int nextAnd = p.get(1) & num;

                List<Integer> next = List.of(nextGcd, nextAnd);
                curr.put(next, curr.getOrDefault(next,0)+count);
            }

            for(var entry : curr.entrySet()){
                List<Integer> c = entry.getKey();
                if(c.get(0).equals(c.get(1))){//checks Integer objects from -128 to 127 only so its safe to use .equals (or) unbox to primitive int to use ==
                    ans+=entry.getValue();
                }
            }
            prev = curr;

        }
        return ans;
    }
}