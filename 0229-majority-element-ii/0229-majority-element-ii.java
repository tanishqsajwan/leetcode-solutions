class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int num1=Integer.MIN_VALUE;
        int count1 = 0;
        int num2=Integer.MIN_VALUE;
        int count2 = 0;
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0 ; i < nums.length ; i++){
            if(count1 == 0 &&nums[i] != num2){
            count1 = 1;
            num1 = nums[i];
            }
            else if(count2 == 0 && nums[i] != num1){
                count2 = 1;
                num2 = nums[i];
            }
            else if(num1 == nums[i]) count1++;
            else if(num2 == nums[i]) count2++;
            else {
                count1--;
                count2--;
            }
        }
        count1 = 0;
        count2 = 0;
        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i] == num1) count1++;
            else if( nums[i] == num2) count2++;
        }
        int min= (int)Math.floor(nums.length /3) + 1;
         if(count1 >= min)
         list.add(num1);
         if(count2 >= min)
         list.add(num2);
        return  list;
    }
}