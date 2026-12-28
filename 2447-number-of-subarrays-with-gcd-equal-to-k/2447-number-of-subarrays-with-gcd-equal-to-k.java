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
        for(int i=0;i<n;i++){
            int prevgcd = 0;
            for(int j=i;j<n;j++){
                int currgcd = gcd(prevgcd,nums[j]);
                if(currgcd==k){
                    ans+=1;
                }
                prevgcd=currgcd;
            }
        }
        return ans;
    }
}