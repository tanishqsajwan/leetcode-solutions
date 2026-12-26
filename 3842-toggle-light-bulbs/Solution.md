# DAILY||USING HASHSET||3842. Toggle Light Bulbs

# Code
```java []
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> store = new HashSet<>();
        for(int i = 0 ; i < bulbs.size() ; i++){ 
            int key = bulbs.get(i);
            if(store.contains(key)){
                store.remove(key);
            }
            else store.add(key);
        }
        List<Integer> result = new ArrayList<>(store);
        result.sort(Comparator.naturalOrder());   
        return store.isEmpty() ? new ArrayList<>() : result;
    }
}
    }
}
```
```python []
class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        store = set()
        for b in bulbs:
            if b in store:
                store.remove(b)
            else:
                store.add(b)
        return sorted(store)   

```