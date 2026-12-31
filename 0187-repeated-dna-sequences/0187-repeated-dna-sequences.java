class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        Set<String> store = new HashSet<>();
        Set<String> repeated = new HashSet<>();
        for(int i = 0 ; i < s.length() - 9 ; i++){
            String str = s.substring(i , i+10);
            if(store.contains(str)){
                repeated.add(str);
            }
            else store.add(str);
        }
        return new ArrayList<>(repeated);
    }
}