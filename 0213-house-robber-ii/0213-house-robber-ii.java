class Solution {
    public int rob(int[] nums) {
        if(nums.length < 2){
            return nums[0];
        }
        int[] nolast =new int[nums.length-1];
        int[] nofirst =new int[nums.length-1];
        for(int i = 0 ; i < nums.length-1 ; i++){
            nofirst[i] = nums[i+1];
            nolast[i] = nums[i];
        }
        int op1 = robhelper(nolast);
        int op2 = robhelper(nofirst);
        return Math.max(op1 , op2);
    }
    private int robhelper(int[] rob){
         if(rob.length < 2){
            return rob[0];
        }
        int[] a =new int[rob.length];
        a[0] = rob[0];
        a[1] = Math.max(rob[0] , rob[1]);
        for(int i = 2 ; i< rob.length ; i++) a[i]=Math.max(a[i-2]+rob[i] , a[i-1]);

        return a[rob.length-1];
    }
}