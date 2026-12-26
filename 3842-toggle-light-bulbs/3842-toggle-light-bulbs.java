class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        int b[] = new int[100];
        for (int n : bulbs){
            b[n-1] = (b[n-1] == 0) ? 1 : 0;
        }

        for (int i = 0; i<100; i++){
            if (b[i] == 1)
                ans.add(i+1);
        }
        return ans;
    }
}