class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<Map.Entry<Integer, Integer>> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(b.getValue(), a.getValue()));
        pq.addAll(map.entrySet());
        int[] ans = new int[k];
        int l = 0;
        while(k > 0){
            Map.Entry<Integer,Integer> p = pq.poll();
            int key = p.getKey();
            ans[l] = key;
            l++;
            k--;
        }
        return ans;
    }
}