# Count Numbers with Unique Digits

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer `n`, return the count of all numbers with unique digits, `x`, where `0 <= x < 10n`.

 

Original
Java
 **Example 1:** 

```
Input: n = 2
Output: 91
Explanation: The answer should be the total numbers in the range of 0 ≤ x < 100, excluding 11,22,33,44,55,66,77,88,99

```

 **Example 2:** 

```
Input: n = 0
Output: 1

```

 

 **Constraints:** 

- 0 <= n <= 8

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 41.6 MB (beats 41.15%)  
**Submitted:** 2026-12-09T11:39:50.813Z  

```java
class Solution {
    public int countNumbersWithUniqueDigits(int n) {
        if (n == 0) return 1;
        int ans = 10;          
        int uniqueDigits = 9;  
        for (int availableNum = 9; n > 1 && availableNum > 0; --n, --availableNum) {
            uniqueDigits *= availableNum;
            ans += uniqueDigits;
        }
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/count-numbers-with-unique-digits/)