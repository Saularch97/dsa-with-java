package dp.backtracking;

import java.util.ArrayList;
import java.util.List;

public class Permutations {
    public List<List<Integer>> permute(int[] nums) {
        // 1, 2, 3
        List<List<Integer>> list = new ArrayList<>();
        backtrack(list, new ArrayList<>(), nums);
        return list;
    }

    private void backtrack(List<List<Integer>> list, List<Integer> tempList, int [] nums){
        if(tempList.size() == nums.length) {
            list.add(new ArrayList<>(tempList)); // [[1,2,3], [1,3,2], ...]
        } else{
            for(int i = 0; i < nums.length; i++){ 
                if(tempList.contains(nums[i])) continue; // element already exists, skip
                tempList.add(nums[i]); // in the first call tempList = [1], in the second [1,2], in the third [1,2,3] an then hit base case
                backtrack(list, tempList, nums);
                // backtrack, remove last element, and the for resumes from where it left off
                // so tempList goes back to [1,2] and then adds 3rd element again to form [1,3,2] and so on
                tempList.remove(tempList.size() - 1); 
            }
        }
    } 
}
