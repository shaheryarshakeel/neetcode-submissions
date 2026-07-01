class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        value_map = {}

        for i, n in enumerate(nums):
            if target - n in value_map:
                return [value_map[target - n], i]
            
            value_map[n] = i
        