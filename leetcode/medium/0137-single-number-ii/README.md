# Single Number II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums` where every element appears  **three times**  except for one, which appears  **exactly once**.  *Find the single element and return it*.

You must implement a solution with a linear runtime complexity and use only constant extra space.

 

Original
Java
 **Example 1:** 

```
Input: nums = [2,2,3,2]
Output: 3

```

 **Example 2:** 

```
Input: nums = [0,1,0,1,0,1,99]
Output: 99

```

 

 **Constraints:** 

- 1 <= nums.length <= 3 * 104
- -231 <= nums[i] <= 231 - 1
- Each element in nums appears exactly three times except for one element which appears once.

## Solution

**Language:** Java  
**Runtime:** 0 ms  
**Memory:** 42.1 MB  
**Submitted:** 2026-12-03T05:05:26.897Z  

```java
class Solution {
    // public int singleNumber(int[] nums) {
    //     int ans = 0;
    //     for(int i=0;i<nums.length;i++){
    //         int count=0;
    //         int j = 0;
    //         while(j<nums.length){
    //             if(nums[i]==nums[j]){
    //                 count++;
    //                 j++;
    //             }
    //             else{
    //                 j++;
    //             }
    //         }
    //         if(count==1){
    //             ans= nums[i];
    //         }
    //     }
    //     return ans;
    // }

    // public int singleNumber(int[] nums) {
    // Map<Integer, Integer> map = new HashMap<>();
    // for (int x : nums)
    //     map.put(x, map.getOrDefault(x, 0) + 1);
    // for (int x : map.keySet())
    //     if (map.get(x) == 1) return x;
    // return -1;
    // }
     public int singleNumber(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            if (!seen.add(x)) {
                seen.remove(x);  // appeared twice → remove
            }
        }
        return seen.iterator().next();
    }   
}


```

---

[View on LeetCode](https://leetcode.com/problems/single-number-ii/)