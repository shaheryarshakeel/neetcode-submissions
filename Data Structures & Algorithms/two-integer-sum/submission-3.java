class Solution {
    public int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> indexByValue = new HashMap<>();

        for (int i = 0; i < nums.length; i++){

            int complement = target - nums[i]; 

            if (indexByValue.containsKey(complement)){
                return new int[] {indexByValue.get(complement), i};
            }

            indexByValue.put(nums[i], i);
        }

        return new int[]{};
    }
}

//initialize a map to track the passed indices
//traverse through the array and subtrace each value with target
//check the map if the complement value exist
//if yes, return the index of the key and current value index
//if not, continue the traversal

//REPEAT
//Clarify
//Examples
//Brainstorm
//one of the ways to solve it is to use two pointers and track the index of already traversed values.
//Implement
//Test
