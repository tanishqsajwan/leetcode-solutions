class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer , Integer > ans = new HashMap<>();
        for(int i =0 ; i < nums.length ; i++) ans.put(nums[i] , i);
        for(int[] op : operations){
            int x = op[0] ; int y = op[1];
            nums[ans.get(x)] = y;
            ans.put(y , ans.get(x));
        }
        return nums;
    }
}