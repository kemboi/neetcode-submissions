class Solution {
    public int[] twoSum(int[] nums, int target) {
       Map<Integer, Integer> elements = new HashMap<>();
    //    for (int i =0; i< nums.length; i++){
    //         elements.put(nums[i], i);
    //    }

    //    for (int i =0; i<nums.length; i++){
    //     int rem = target - nums[i];

    //     if(elements.containsKey(rem) && elements.get(rem) != i){
    //         return new int[]{i, elements.get(rem)};
    //     }
    
    //    } 
    //    return new int[0];
    // }

    for (int i =0; i<nums.length; i++){
        int complement = target - nums[i];
        if(elements.containsKey(complement)){
            return new int[] {elements.get(complement), i};
        }
        elements.put(nums[i], i);
    }
    return new int[0];
    }
}
