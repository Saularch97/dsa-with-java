package array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        
        Arrays.sort(nums);
        
        List<List<Integer>> res = new ArrayList<>();
        

        // we fix the first element and use a two-pointer approach
        // to find the remaining two elements that sum to zero with it
        // for each fixed number we make an two pointer approach to find the other two numbers that complete the triplet
        for (int i = 0; i < nums.length; i++)
        {
            if(i > 0 && nums[i] == nums[i - 1]) continue;

            int first = nums[i];

            int l = i + 1;
            int r = nums.length - 1;

            while (l < r)
            {
                int triplet = first + nums[l] + nums[r];

                if (triplet > 0)
                {
                    r--;
                } else if (triplet < 0) {
                    l++;
                } else {
                    // we found a triplet
                    res.add(List.of(first, nums[l], nums[r]));
                    
                    // after finding a triplet, we move only one pointer to explore new combinations
                    // moving either left or right would work, as long as duplicates are handled properly
                    // here we move the left pointer and skip duplicates to avoid repeated triplets
                    l++;

                    while(l < r && nums[l - 1] == nums[l]) {
                        l++;
                    }
                }
            }
        }

        return res;
    }
}
