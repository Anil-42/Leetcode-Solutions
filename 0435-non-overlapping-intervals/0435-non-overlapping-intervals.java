class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,Comparator.comparingInt(a->(a[1])));
        int n = intervals.length;
        int count=0;
        int last=intervals[0][1];
        for(int i=1;i<n;i++){
            if(intervals[i][0]<last){
                count++;
            }
            else{
                last=intervals[i][1];
            }
        }
        return count;
    }
}