class Solution {
    public int secondHighest(String s) {
        int ans = -1;
        int largest = -1;
        for(int  i = 0 ; i < s.length() ; i++){
            if(Character.isDigit(s.charAt(i))){
                int a = s.charAt(i) - '0';
                if(largest ==a || a == ans ) continue;
                if(a > largest){
                    ans = largest;
                    largest =a;
                }
                else if(a > ans){
                    ans = a;
                }
            }
        }
        return ans;
    }
}