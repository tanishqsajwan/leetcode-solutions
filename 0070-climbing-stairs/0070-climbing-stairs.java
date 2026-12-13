class Solution {
    public int climbStairs(int n) {
        if (n <= 2) return n;
        int prevp=1;
        int prev=2;
        int curr = 0;
        for(int i = 3 ; i <=n ; i++)
     {
        curr = prevp + prev;
        prevp = prev;
        prev = curr;
     }
     return curr;
    }
}