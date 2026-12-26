class Solution {
    public int countGoodNumbers(long n) {
        long mod = 1000000007;
        long even = (n+1)/2;
        long odd = n/2;
        long evenD = power(5, even, mod);
        long oddD = power(4, odd, mod);
        long ans = (evenD * oddD) % mod;

        return (int)ans;

    }
    private long power(long x, long n, long mod){
        if(n == 0){
            return 1;
        }
        long pow = power(x, n/2, mod);
        long dig = (pow * pow) % mod;

        if(n % 2 != 0){
            dig = (x * dig) % mod;
        }

        return dig ;
    }
}