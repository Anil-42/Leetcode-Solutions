class Solution {
    public String minWindow(String s, String t) {
        if(s.length()<t.length()){
            return "";
        }
        char[] arr = s.toCharArray();
        char[] tarr = t.toCharArray();
        int n = arr.length;
        int m = t.length();
        HashMap<Character,Integer> mp = new HashMap<>();
        HashMap<Character,Integer> tmp = new HashMap<>();
        for(int i=0;i<m;i++){
            tmp.put(tarr[i],tmp.getOrDefault(tarr[i],0)+1);
        }

        int l=0;
        int count=0;
        int minlen=Integer.MAX_VALUE,msi=-1,mei=-1;
        for(int r=0;r<n;r++){
            if(tmp.containsKey(arr[r])){
                mp.put(arr[r],mp.getOrDefault(arr[r],0)+1);
                if(tmp.get(arr[r])>=mp.get(arr[r])){
                    count++;
                }

            }

            while(count==m){
                if(r-l+1 < minlen){
                    minlen=r-l+1;
                    msi=l;
                    mei=r;
                }
                if(mp.containsKey(arr[l])){
                    mp.put(arr[l],mp.get(arr[l])-1);
                    if(mp.get(arr[l])<tmp.get(arr[l])){
                        count--;
                    }
                }
                l++;
            }
        }
        return msi == -1 ? "" : s.substring(msi, mei + 1);

    }
}