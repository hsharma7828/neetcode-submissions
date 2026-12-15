class Solution {
    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        backtrack(0, nums, new ArrayList<>(), result);

        return result;
    }

    private void backtrack(
        int index,
        int[] nums,
        List<Integer> current,
        List<List<Integer>> result
    ) {

        // Step 1: Store current subset
        result.add(new ArrayList<>(current));

        // Step 2: Explore remaining elements
        for (int i = index; i < nums.length; i++) {

            // Step 3: Pick element
            current.add(nums[i]);

            // Step 4: Recursive call
            backtrack(i + 1, nums, current, result);

            // Step 5: Undo the choice
            current.remove(current.size() - 1);
        }
    }
}
