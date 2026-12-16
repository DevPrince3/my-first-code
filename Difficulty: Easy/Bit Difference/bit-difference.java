class Solution {
    public static int countBitsFlip(int a, int b) {
        int diff=a^b;
        return Integer.bitCount(diff);
    }
}
