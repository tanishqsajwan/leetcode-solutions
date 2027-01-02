class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        Map<Integer , Integer> dp = new HashMap<>();
        dp.put(0,1);
        for(int n :nums){
            Map<Integer, Integer> tempdp = new HashMap<>();

            for(int sum : dp.keySet()){
                int count = dp.get(sum);

                tempdp.put(sum+n , tempdp.getOrDefault(sum+n , 0) + count);
                tempdp.put(sum-n , tempdp.getOrDefault(sum-n , 0) + count);
            }
            dp = tempdp;
        }
        return dp.getOrDefault(target , 0);
    }
}