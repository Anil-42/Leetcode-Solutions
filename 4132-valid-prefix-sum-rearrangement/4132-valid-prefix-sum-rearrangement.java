class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int n = nums.length;
        long sum=0;
        for(int num:nums){
            sum+=num;
        }
        if(sum==k){
            return new int[]{};
        }
        Arrays.sort(nums);

        if(nums[n-1]>k){
            int t = nums[0];
            nums[0]=nums[n-1];
            nums[n-1]=t;
            return nums;
        }
        sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
            if(sum==k){
                if(nums[n-1]!=nums[i]){
                    int t = nums[i];
                    nums[i]=nums[n-1];
                    nums[n-1]=t;
                    return nums;
                }
                else if(nums[n-1]!=nums[0]){
                    int t = nums[0];
                    nums[0]=nums[n-1];
                    nums[n-1]=t;
                    return nums;
                }
                else{
                    return new int[]{};
                }
            }

        }
        return nums;
    }
}