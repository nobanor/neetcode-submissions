from typing import List # this is used to add type hints for List type

def get_sum(nums: List[int]) -> int:

    sum = 0

    for i in range(len(nums)):
        sum+= nums[i]

    return sum

    pass

def get_min(nums: List[int]) -> int:

    min = nums[0]

    for i in range(len(nums)):
        if nums[i] < min:
            min = nums[i]

    return min

    pass

def get_max(nums: List[int]) -> int:

    max = nums[0]

    for i in range(len(nums)):
        if nums[i] > max:
            max = nums[i]

    return max
    pass

# do not modify below this line
print(get_sum([1, 2, 3, 4, 5]))
print(get_sum([5, 4, 5, 6]))

print(get_min([7, 3, 4, 5]))
print(get_min([5, 4, 5, 6]))

print(get_max([7, 3, 4, 5]))
print(get_max([5, 4, 5, 6]))
