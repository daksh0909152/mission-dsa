
class Solution {
    int[] parent;
    int[] rank;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            if (rootU == rootV) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            for (int[] restriction : restrictions) {
                int x = restriction[0];
                int y = restriction[1];

                int rootX = find(x);
                int rootY = find(y);

                if ((rootU == rootX && rootV == rootY) ||
                    (rootU == rootY && rootV == rootX)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(rootU, rootV);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return;
        }

        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }
}
