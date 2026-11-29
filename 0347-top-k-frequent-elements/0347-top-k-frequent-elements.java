//Brute 
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //create a freq map
        Map<Integer, Integer> freqMap = new HashMap<>();
        for(int i : nums) {
            freqMap.put(i, freqMap.getOrDefault(i, 0) + 1);
        }
        //put entries in a list and sort by frequency(descending order)
        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(freqMap.entrySet());
        list.sort((a, b) -> b.getValue() - a.getValue());
        //take first k elements
        int[] res = new int[k];
        for(int i = 0; i < k; ++i) {
            res[i] = list.get(i).getKey();
        }
        return res;
    }
}