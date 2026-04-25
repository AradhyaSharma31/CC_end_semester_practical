class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        List<Integer> list = new ArrayList<>();
        
        for (int i = 0; i < nums.length - (k - 1); i++) {
            int max = nums[i];
            for (int j = i; j < (i + k); j++) {
                max = Math.max(nums[j], max);
            }
            list.add(max);
        }

        int[] result = new int[list.size()];
        for (int i = 0; i < result.length; i++) {
            result[i] = list.get(i);
        }

        return result;
    }
}