class Solution {
    public int secondHighest(String s) {
        int firstL = -1;
        int secondL = -1;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int num = ch-'0';

                if(num > firstL){
                    secondL = firstL;
                    firstL = num;
                }else if(num > secondL && num != firstL){
                    secondL = num;
                }
            }
        }
        return secondL;
    }
}