class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalSum=0,currSum=0;
        int mindiff=Integer.MAX_VALUE;
        int index=-1;
        int n = nums.length;
        for(int num : nums){
            totalSum+=num;
        }
        for(int i=0;i<n;i++){
            currSum+=nums[i];
            long leftAvg=currSum/(i+1);
            long rightAvg=(i==n-1)?0:((totalSum-currSum)/(n-i-1));
            int diff=(int)Math.abs(leftAvg-rightAvg);
            if(diff<mindiff){
                mindiff=diff;
                index=i;
            }
        }
        return index;
    }
}