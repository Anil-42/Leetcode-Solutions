class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] on = new int[101];
        for(int bulb : bulbs){
            on[bulb]^=1;
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(on[i]==1){
                ans.add(i);
            }
        }
        return ans;
    }
}