class Solution {
    public long countSubarrays(int[] nums, int minK, int maxK) {
        int n = nums.length;
        int minid=-1;
        int maxid=-1;
        int badid=-1;
        long count=0;
        for(int i=0;i<n;i++){
            if(nums[i]<minK || nums[i]>maxK){
                badid=i;
            }
            if(nums[i]==minK){
                minid=i;
            }
            if(nums[i]==maxK){
                maxid=i;
            }
            int vs=Math.min(minid,maxid);
            if(vs>badid){
                count+=(vs-badid);
            }
        }
        return count;
    }
}