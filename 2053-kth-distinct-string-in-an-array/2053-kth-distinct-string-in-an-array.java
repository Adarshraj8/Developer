class Solution {
    public String kthDistinct(String[] arr, int k) {
        // 1. Count the frequency of every string
        Map<String, Integer> freqMap = new HashMap<>();
        for (String str : arr) {
            freqMap.put(str, freqMap.getOrDefault(str, 0) + 1);
        }

        // 2. Loop through arr in its original order to find the kth distinct string
        for (String str : arr) {
            if (freqMap.get(str) == 1) {
                k--;
                if (k == 0) {
                    return str;
                }
            }
        }

        // Fewer than k distinct strings found
        return "";
    }

}