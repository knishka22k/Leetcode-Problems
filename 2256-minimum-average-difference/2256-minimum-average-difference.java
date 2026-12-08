class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long min = Integer.MAX_VALUE;
        long sumT = 0;
        long sumL = 0;
        long sumR = 0;
        int minI = 0;

        for(int i=0; i<n; i++){
            sumT += nums[i];
        }


        for(int i=0; i<n; i++){
            sumL += nums[i];
            sumR = sumT - sumL;
            long avgA = sumL/(i+1);
            long avgB = sumR/Math.max(1, (n-1-i));

            long diff = Math.abs(avgA - avgB);

            if(diff < min){
                min = diff;
                minI = i;
            }
        }
        return minI;
    }
}