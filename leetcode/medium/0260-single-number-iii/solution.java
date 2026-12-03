class Solution {
    public int[] singleNumber(int[] nums) {
        int[] ans = new int[2];
        Map<Integer, Integer> map = new HashMap<>();
        for (int x : nums) {
            map.put(x, map.getOrDefault(x, 0) + 1);
        }
        int a = 0, b = 0, count = 0;
        for (Map.Entry<Integer, Integer> e : map.entrySet()) {
            if (e.getValue() == 1) {
                count++;
                if (count == 1)
                    a = e.getKey();
                else
                    b = e.getKey();
            }
        }
        ans[0] = a;
        ans[1] = b;
        return ans;
    }
}