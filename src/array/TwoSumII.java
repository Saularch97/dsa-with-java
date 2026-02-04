package array;

public class TwoSumII {
    // this aproach is for when the list is already sorted
    public int[] twoSum(int[] nums, int target) {
        int l = 0, r = nums.length - 1;

        while (nums[l] + nums[r] != target) {
            if (nums[l] + nums[r] < target) l++;
            else r--;
        }


        return new int[] {l+1, r+1};
    }

}

