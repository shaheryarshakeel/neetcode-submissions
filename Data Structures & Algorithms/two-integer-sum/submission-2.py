class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        #iterate through the given list
        #in each iteration subtract target with the current value
        #if the result exist in the hashmap
        #return the hashmap index and current index
        #else add a hashmap entry for the current index and value

        nums_map = {}

        for index, val in enumerate(nums):
            res = target - val

            if res in nums_map:
                return [nums_map.get(res), index] 
            
            nums_map[val] = index

        #return [0,0]