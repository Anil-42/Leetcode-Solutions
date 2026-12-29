class Solution {
    int gcd(int a, int b ){
        while(b!=0){
            int t = b;
            b=a%b;
            a=t;
        }
        return a;
    }
    public int findGCD(int[] nums) {
        int mn = nums[0];
        int mx = nums[0];
        int n = nums.length;
        for(int i=1;i<n;i++){
            if(nums[i]<=mn){
                mn=nums[i];
            }
            if(nums[i]>mx){
                mx=nums[i];
            }
        }
        return gcd(mx,mn);
    }
}