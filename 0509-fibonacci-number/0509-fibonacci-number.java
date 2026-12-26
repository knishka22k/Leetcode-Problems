class Solution {
    public int fib(int n) {
        if(n == 1 || n == 0){
            return n;
        }
        int fn = fib(n-2) + fib(n-1);
        return fn;
    }
}