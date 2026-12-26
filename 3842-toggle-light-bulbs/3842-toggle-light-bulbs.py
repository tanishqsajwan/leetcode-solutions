class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        store = set()
        for b in bulbs:
            if b in store:
                store.remove(b)
            else:
                store.add(b)
        return sorted(store)   