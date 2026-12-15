class Solution {
    int replaceBit(int n, int k) {
        int bits=32-Integer.numberOfLeadingZeros(n);
        if(k<1||k>bits) return n;
        return (n & ~(1<<bits-k));
    }
}