class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        if(nums == null || nums.length == 0){
            return new int[0];
        }
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        List<Integer>[] bucket = new List[n + 1];
        for(int key : map.keySet()){
            int freq = map.get(key);
            if(bucket[freq] == null){
                bucket[freq] = new ArrayList<>();
            }
            bucket[freq].add(key);
        }
        int[] result = new int[k];
        int count = 0;
        for(int i = n; i >= 0; i--){
            List<Integer> curr = bucket[i];
            if(curr == null){
                continue;
            }
            for(int key : curr){
                result[count++] = key;
                if(count == k){
                    return result;
                }
            }
        }
        return new int[0];
    }
}
