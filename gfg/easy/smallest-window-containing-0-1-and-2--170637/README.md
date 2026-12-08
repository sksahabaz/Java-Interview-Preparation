# Smallest Window With 0, 1 and 2

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string  **s**  consisting only of the characters ' **0'**, ' **1'**  and ' **2'**, determine the length of the smallest substring that contains all three characters at least once.

If no such substring exists, return  **-1**.

 **Examples :** 

```
Input: s = "10212"
Output: 3
Explanation: The substring "102" is the shortest substring that contains all three characters '0', '1', and '2', so the answer is 3.
```

```
Input: s = "12121"
Output: -1
Explanation: The character '0' is not present in the string, so no substring can contain all three characters '0', '1', and '2'. Hence, the answer is -1.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T13:48:23.418Z  

```java
class Solution {
    public int smallestSubstring(String s) {


    int left =0;
    int freq[] = new int[3];
    int minLength = Integer.MAX_VALUE;
    
    for(int right =0;right<s.length();right++){
        
        freq[s.charAt(right)-'0']++;
        
        while(freq[0]>0 && freq[1]>0 && freq[2]>0){
            
            minLength = Math.min(minLength ,right-left+1);
            
            freq[s.charAt(left)- '0']--;
            left++;
            
        }
        
        
        
    }


  return minLength == Integer.MAX_VALUE ? -1: minLength;
         
    }
};

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/smallest-window-containing-0-1-and-2--170637/1)