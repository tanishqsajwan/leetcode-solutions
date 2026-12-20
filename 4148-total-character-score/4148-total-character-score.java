class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character , Integer> freqmap = new HashMap<>(); 
        for(int i = 0 ; i < limits.length ; i++){
            freqmap.put(chars.charAt(i) , limits[i]);
        }
        int total = 0;
        for(int i = 0 ; i < word.length() ; i++){
            if(freqmap.containsKey(word.charAt(i))&&freqmap.get(word.charAt(i)) != 0){
                total++;
                freqmap.put(word.charAt(i) , freqmap.get(word.charAt(i)) - 1);
            }
        }
        return total;
    }
}