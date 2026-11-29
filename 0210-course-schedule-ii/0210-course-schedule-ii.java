class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
         List<List<Integer>> result = new ArrayList<>();
        for(int i = 0 ; i < numCourses ; i++){
            result.add(new ArrayList<>());
        }
        int m = prerequisites.length;
        for(int i = 0 ;  i < m ; i++){
            result.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }
        int[] indegree = new int[numCourses];
        for(int i = 0 ; i < numCourses ; i++){
            for(int it : result.get(i)){
                indegree[it]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i = 0 ; i < numCourses ; i++){
            if(indegree[i] == 0) q.offer(i);
        }

        List<Integer> ans = new ArrayList<>();
        while(!q.isEmpty()){
            int top = q.poll();
            ans.add(top);
            for( int nei : result.get(top)){
                indegree[nei]--;
                if(indegree[nei] == 0) q.offer(nei);
            }
        }
       if (ans.size() != numCourses) return new int[]{};
return ans.stream().mapToInt(Integer::intValue).toArray();   
    }
}