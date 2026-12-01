class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        for (int a = 0; a < nums.length - 2; a++) {
            if (nums[a] > 0)
                break;
            if (a > 0 && nums[a] == nums[a - 1])
                continue;
            int b = a + 1, c = nums.length - 1;
            while (b < c) {
                int sum = nums[a] + nums[b] + nums[c];
                if (sum == 0) {
                    ans.add(Arrays.asList(nums[a], nums[b], nums[c]));
                    b++;
                    c--;
                    while (b < c && nums[b] == nums[b - 1]) b++;
                } else if (sum > 0) {
                    c--;
                } else {
                    b++;
                }
            }
        }
        return ans;
    }
}
