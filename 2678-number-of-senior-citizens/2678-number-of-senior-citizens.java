class Solution {
    public int countSeniors(String[] details) {
        int count = 0;
        for (String info : details) {
            char tens = info.charAt(11);
            char ones = info.charAt(12);
            if (tens > '6' || (tens == '6' && ones > '0')) {
                count++;
            }
        }
        return count;
    }
}