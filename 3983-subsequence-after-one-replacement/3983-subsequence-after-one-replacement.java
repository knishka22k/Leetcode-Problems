class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if(n > m){
            return false;
        }
        
        int notUsed = 0;
        int used = 0;

        for(int i=0; i<m; i++){
            char ch = t.charAt(i);
            int nextUsed = used;
            if(used < n && ch == s.charAt(used)){
                nextUsed = used + 1;
            }
            used = Math.max(nextUsed , notUsed + 1);

            if (notUsed < n && ch == s.charAt(notUsed)) {
                notUsed++;
            }
        }
        return used >= n;
    }
}