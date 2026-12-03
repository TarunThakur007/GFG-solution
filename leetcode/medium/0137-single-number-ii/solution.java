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

