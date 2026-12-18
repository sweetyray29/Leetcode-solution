class Solution {
    public int maximumUnits(int[][] mat,int t_size) {
        int len=mat.length;
        Arrays.sort(mat,(a,b)->b[1]-a[1]);
        int total=0;
        for(int i=0;i<len;i++){
            int boxes=Math.min(mat[i][0],t_size);
            total+=boxes*mat[i][1];
            t_size-=boxes;
            if(t_size==0) break;
        }
        return total;
    }
}