class Solution {
    public int minimumHammingDistance(int[] source, int[] target, int[][] allowedSwaps) {
        int n = source.length;

        UnionFind uf = new UnionFind(n);
        for (int[] indexes : allowedSwaps) {
            uf.unify(indexes[0], indexes[1]);
        }
        int res = 0;
        boolean[] vis = new boolean[n];
        for (int i = 0; i < n; i++) {
            uf.find(i);
        }

        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int group = uf.parent[i];
            List<Integer> list = map.getOrDefault(group, new ArrayList<>());
            list.add(i);
            map.put(group, list);
        }

        for (List<Integer> list : map.values()) {
            Map<Integer, Integer> tMap = new HashMap<>();
            for (int i = 0; i < list.size(); i++) {
                int c = tMap.getOrDefault(source[list.get(i)], 0);
                c++;
                tMap.put(source[list.get(i)], c);
            }
            for (int x : list) {

                if (!tMap.containsKey(target[x])) {
                    res++;
                } else {
                    int c = tMap.remove(target[x]);
                    c--;
                    if (c > 0) {
                        tMap.put(target[x], c);
                    }
                }
            }
        }
        return res;
    }
}

class UnionFind {
    int edges;
    int[] parent;
    int[] sizes;
    int numberOfElements;

    public UnionFind(int edges) {
        this.edges = edges;
        parent = new int[edges];
        for (int i = 0; i < parent.length; i++) {
            parent[i] = i;
        }
        sizes = new int[edges];
        Arrays.fill(sizes, 1);
        numberOfElements = edges;

    }

    public int getNumberOfElements() {
        return numberOfElements;
    }

    public boolean isConnected(int node1, int node2) {
        return find(node1) == find(node2);
    }

    public int find(int p) {

        int root = p;
        while (root != parent[root]) root = parent[root];

        while (p != root) {
            int next = parent[p];
            parent[p] = root;
            p = next;
        }

        return root;
    }

    public boolean unify(int node1, int node2) {
        if (isConnected(node1, node2)) {
            return false;
        }

        int parent1 = find(node1);
        int parent2 = find(node2);

        if (sizes[parent1] < sizes[parent2]) {
            sizes[parent2] += sizes[parent1];
            parent[parent1] = parent2;
            sizes[parent1] = 0;
        } else {
            sizes[parent1] += sizes[parent2];
            parent[parent2] = parent1;
            sizes[parent2] = 0;
        }
        numberOfElements--;
        return true;
    }

    public void reset(int p) {
        parent[p] = p;
        sizes[p] = 1;
        numberOfElements++;
    }
}