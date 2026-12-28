class Solution {
    int gcd(int a, int b){
        while(b!=0){
            int temp = b;
            b = a%b;
            a=temp;
        }
        return a;
    }
    public int subarrayGCD(int[] nums, int k) {
        int n = nums.length;
        int ans=0;
       HashMap<Integer,Integer> prev = new HashMap<>();
       for(int num : nums){
            HashMap<Integer, Integer> curr = new HashMap<>();
            curr.put(num,1);
            for(var entry : prev.entrySet()){
                int nextgcd = gcd(entry.getKey(),num);
                int count = entry.getValue();

                curr.put(nextgcd,curr.getOrDefault(nextgcd,0)+count);
            }
            for(var entry : curr.entrySet()){
                if(entry.getKey()==k){
                    ans+=entry.getValue();
                }
            }
            prev=curr;
       }
       return ans;
    }
}