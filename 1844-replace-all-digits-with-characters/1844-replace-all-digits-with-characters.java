class Solution {
    public String replaceDigits(String s) {
        char arr[] = s.toCharArray();
        for(int i=0; i<arr.length; i++){
            if(Character.isDigit(arr[i])){
                int dig = arr[i] - '0' ;
                char ch = (char)(arr[i-1] + dig);
                arr[i] = ch;
            }
        }
        return new String(arr);
    }
}