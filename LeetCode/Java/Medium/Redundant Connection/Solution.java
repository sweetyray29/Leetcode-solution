class Solution {
    int[] parent;
    public int find(int x) {
        if(parent[x] == x) {
            return x;
        }
        return parent[x] = find(parent[x]);
    }
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        parent = new int[n + 1];
        for(int i = 1; i <= n; i++) {
            parent[i] = i;
        }
        for(int[] edge : edges) {
            int x = edge[0];
            int y = edge[1];
            int rootX = find(x);
            int rootY = find(y);
            if(rootX == rootY) {
                return edge;
            }
            parent[rootX] = rootY;
        }
        return new int[0];
    }
}
