class Solution {
    public int[] getNoZeroIntegers(int n) {
        int[] ans = new int[2];
        for(int i=1;i<n;i++){
            if(!haszero(i) && !haszero(n-i)){
                ans[0]=i;
                ans[1]=n-i;
            }
        }
        return ans;
    }
    boolean haszero(int n){
        while(n>0){
            int a = n%10;
            if(a==0){return true;}
            n/=10;
        }
        return false;
    }
}