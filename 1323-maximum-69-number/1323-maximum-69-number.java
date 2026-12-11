class Solution {
    public int maximum69Number (int num) {
        List<Integer> q=new ArrayList<>();
        while(num>0){
            q.add(num%10);
            num/=10;
        }
        int res=0;
        boolean found=true;
        for(int i=q.size()-1;i>=0;i--){
            int x=q.get(i);
            if(x==6 && found){
                x=9;
                found=false;
            }
            res=res*10+x;
        }
        return res;
    }
}