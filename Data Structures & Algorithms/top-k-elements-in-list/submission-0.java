class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqByNum = new HashMap<>();

        for (int num : nums) {
            freqByNum.merge(num, 1, Integer::sum);
        }

        List<Map.Entry<Integer, Integer>> sortedByFreq = new ArrayList<>(freqByNum.entrySet());

        sortedByFreq.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

        int[] topK = new int[k];

        for (int i = 0; i < k; i++) {
            topK[i] = sortedByFreq.get(i).getKey();
        }

        return topK;
    }
}
