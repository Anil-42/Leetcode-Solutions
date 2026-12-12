class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        long max1=Math.abs((long)nums[0]);
        long max2=0;
        for(int i=1;i<n;i++){
            int v=Math.abs(nums[i]);
            if(v>max1){
                max2=max1;
                max1=v;
            }
            else if(v>max2){
                max2=v;
            }
        }
        if(max1==0 || max2==0){
            return 0;
        }
        return (long)(max1*max2*1e5);
    }
}