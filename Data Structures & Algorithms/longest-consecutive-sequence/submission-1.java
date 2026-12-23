class Solution {
    public int longestConsecutive(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>(); 
        int result = 0;
        for(int num : nums){
            if(!counts.containsKey(num)){
                int left = counts.getOrDefault(num-1, 0);
                int right = counts.getOrDefault(num+1, 0);

                int length = left + right + 1;

                counts.put(num, length);
                counts.put(num-left, length);
                counts.put(num+right, length);

                result = Math.max(result, length);
            }
        }
        return result;
    }
}