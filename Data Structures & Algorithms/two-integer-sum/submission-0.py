class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:

        track = {}

        for i in range(0, len(nums)):
            diff = target - nums[i]
            if diff in track:
                return [track[diff], i]
            else:
                track[nums[i]] = i

        return []
        