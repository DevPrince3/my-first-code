class Solution {
    boolean isPowerOfTwo(int n) {
        return ((n&(n-1))==0);
    }
    boolean isSquare(int n) {
        long root=(long)(Math.sqrt(n));
        return (root*root==n);
    }
    boolean isPowerOfFour(int n) {
        return isPowerOfTwo(n) && isSquare(n);
    }
}