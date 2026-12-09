class TreeAncestor {
    int m=0;
    int[][] up;
    public TreeAncestor(int n, int[] arr) {
        int t=1;
        while(t<=n){
            t<<=1;
            m++;
        }
        up = new int[n][m];
        for (int i = 0; i < n; i++) {
            up[i][0] = arr[i];
        }
        for(int j=1;j<m;j++){
            for(int i=0;i<n;i++){
                if(up[i][j-1]==-1){
                    up[i][j]=-1;
                }
                else{
                    up[i][j]=up[up[i][j-1]][j-1];
                }
            }
        }
    }
    
    public int getKthAncestor(int node, int k) {
        for(int j=0;j<m;j++){
            if(((k>>j)&1)==1){
                node=up[node][j];
                if(node==-1) return -1;
            }
        }
        return node;
    }
}

/**
 * Your TreeAncestor object will be instantiated and called as such:
 * TreeAncestor obj = new TreeAncestor(n, parent);
 * int param_1 = obj.getKthAncestor(node,k);
 */