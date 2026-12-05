


class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        int[] freq = new int[2001];
        boolean[] visited = new boolean[2001];

        for (int i = 0; i < nums.length; i++) {
            freq[nums[i] + 1000]++;
        }

        int[] result = new int[k];

        for (int i = 0; i < k; i++) {

            int max = -1;
            int index = -1;

            for (int j = 0; j < nums.length; j++) {

                int idx = nums[j] + 1000;

                if (!visited[idx] && freq[idx] > max) {
                    max = freq[idx];
                    index = idx;
                }
            }

            result[i] = index - 1000;
            visited[index] = true;
        }

        return result;
    }
}
