import java.util.*;

class TwoSum {
    List<int[]> findTwoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        List<int[]> res = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            int c = target - nums[i];
            if (map.containsKey(c)) {
                res.add(new int[]{map.get(c), i});
            }
            map.put(nums[i], i);
        }
        return res;
    }
}