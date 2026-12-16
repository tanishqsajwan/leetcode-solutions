class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String , ArrayList<String>> store = new HashMap<>();
        for(String s: strs){
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            if(!store.containsKey(key)){
                store.put(key , new ArrayList<>());
            }
            store.get(key).add(s);
        }
        return new ArrayList<>(store.values());
    }
}