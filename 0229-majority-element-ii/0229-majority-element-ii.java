class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int a : nums){
            if (!map.containsKey(a)){
                map.put(a, 1);
            }else{
                map.put(a, map.get(a)+1);
            }
        }

        int k = nums.length/3;
        for (int x : map.keySet()){
            if (map.get(x) > k)
                ans.add(x);
        }
        return ans;
    }
}