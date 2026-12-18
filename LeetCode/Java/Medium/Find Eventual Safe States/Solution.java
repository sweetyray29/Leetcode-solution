class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {

        int n = graph.length;

        ArrayList<Integer>[] rev = new ArrayList[n];

        int[] indegree = new int[n];

        for(int i = 0; i < n; i++) {
            rev[i] = new ArrayList<>();
        }

        for(int i = 0; i < n; i++) {
            for(int j : graph[i]) {
                rev[j].add(i);
                indegree[i]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < n; i++) {
            if(indegree[i] == 0) {
                q.add(i);
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        while(!q.isEmpty()) {
            int node = q.poll();
            ans.add(node);

            for(int x : rev[node]) {
                indegree[x]--;

                if(indegree[x] == 0) {
                    q.add(x);
                }
            }
        }

        Collections.sort(ans);
        return ans;
    }
}