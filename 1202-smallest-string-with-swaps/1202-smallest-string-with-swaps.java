class Solution {
    class DSU{
        int[] size ;
        int[] parent ;
        public DSU(int n ){
            size = new int[n];
            parent = new int[n];
            for(int i = 0 ; i < n ;i++){
                parent[i]=i;
                size[i]=1;
            }
        }

        public boolean union(int u , int v){
            int up = find(u);
            int vp = find(v);
            if(up==vp) return false;
            if(size[up] >= size[vp]){
                parent[vp]=up;
                size[up]+=size[vp];
            }else{
                parent[up]=vp;
                size[vp]+=size[up];
            }
            return true;
        }

        public int find(int x){
            if(x!=parent[x]){
                parent[x]= find(parent[x]);
            }
           return  parent[x];
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        char[] ch = s.toCharArray();
        DSU dsu = new DSU(n);
        for( List<Integer> pair : pairs){
            int u = pair.get(0);
            int v = pair.get(1);
            dsu.union(u,v);
        }

      Map<Integer, PriorityQueue<Character>> map = new HashMap<>();
        for( int i  = 0 ; i < n ; i++){
            int root =dsu.find(i);
            map.putIfAbsent(root, new PriorityQueue<>());
            map.get(root).add(ch[i]);
        }
        StringBuilder ans = new StringBuilder();
        for( int i  = 0 ; i < n ; i++){
             int root =dsu.find(i);
             ans.append(map.get(root).poll());

        }
        return ans.toString();
        
    }
}