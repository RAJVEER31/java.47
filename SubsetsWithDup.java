import java.util.*;
public class SubsetsWithDup {
    Set<List<Integer>> output = new HashSet<>();
    public List<List<Integer>> subsetsWithDup(int[]nums){
        int n = nums.length;
        Arrays.sort(nums);
        helper(0, new ArrayList<Integer>(),nums);
        List<List<Integer>> ans = new ArrayList<>(output);
        return ans;
    }
    public void helper(int i, ArrayList<Integer> curr, int[] nums) {
        if (i == nums.length) {
            output.add(new ArrayList<>(curr));
            return;
        }
        helper(i + 1, curr, nums);
        curr.add(nums[i]);
        helper(i+1, curr, nums);
        curr.remove(curr.size() - 1);
    }
    public static void main(String[] args) {
        SubsetsWithDup solution = new SubsetsWithDup();
        int[] nums = {1,2,2};
        List<List<Integer>> result = solution.subsetsWithDup(nums);
        System.out.println(result);
    }
}
