class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Arrays.sort(nums);
        // int arr[] =new int[k];
        HashMap<Integer,Integer> eran=new LinkedHashMap<>();
        for(int i:nums) eran.put(i,eran.getOrDefault(i,0)+1);
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
            (a, b) -> eran.get(a) - eran.get(b)
        );
        for (int key : eran.keySet()) {
            minHeap.add(key);
            if (minHeap.size() > k) {
                minHeap.poll(); // Removes the element with the smallest frequency
            }
        }

        // 4. Build the result array
        int[] arr = new int[k];
        for (int i = 0; i < k; i++) {
            arr[i] = minHeap.poll();
        }
        
        return arr;
        
    }
}