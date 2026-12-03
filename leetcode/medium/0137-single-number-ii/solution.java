class Solution {
    public int singleNumber(int[] nums) {
        int ans = 0;
        for(int i=0;i<nums.length;i++){
            int count=0;
            int j = 0;
            while(j<nums.length){
                if(nums[i]==nums[j]){
                    count++;
                    j++;
                }
                else{
                    j++;
                }
            }
            if(count==1){
                ans= nums[i];
            }
        }
        return ans;
    }
}