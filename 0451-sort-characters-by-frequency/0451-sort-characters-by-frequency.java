class Solution {
    public String frequencySort(String s) {
        int freq[] = new int[128];
        //freq count
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            freq[ch]++;
        }
        StringBuilder ans = new StringBuilder();
        //freq from highest to lowest
        for(int i=s.length(); i>0; i--){
            for(int j=0; j<128; j++){
                if(freq[j] == i){
                    for(int k=0; k<i; k++){
                        ans.append((char)j);
                    }
                }
            }
        }
        return ans.toString();
    }
}