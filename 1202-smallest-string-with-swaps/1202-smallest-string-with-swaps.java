class Solution {
    int parent[];
    int rank[];

    public int find(int x){
        if (parent[x] != x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    public void union(int a, int b){
        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB){
            return;
        }

        if (rank[rootA] > rank[rootB]){
            parent[rootB] = rootA; 
        }
        else if (rank[rootA] < rank[rootB]){
            parent[rootA] = rootB;
        }
        else{
            parent[rootB] = rootA;
            rank[rootA]++;
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        parent = new int[n];
        rank = new int[n];

        for (int i=0; i<n; i++){
            parent[i] = i;
        }

        for (List<Integer> pair : pairs){
            union(pair.get(0), pair.get(1));
        }
        
        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i=0; i<n; i++){
            int root = find(i);

            map.putIfAbsent(root, new ArrayList<>());
            map.get(root).add(i);
        }

        char arr[] = s.toCharArray();

        for (List<Integer> idx : map.values()){
            List<Character> chars = new ArrayList<>();

            for (int index : idx){
                chars.add(arr[index]);
            }

            Collections.sort(chars);

            for (int j=0; j<idx.size(); j++){
                arr[idx.get(j)] = chars.get(j);
            }
        }
        return new String(arr);
    }
}