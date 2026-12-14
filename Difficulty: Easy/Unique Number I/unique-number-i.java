class Solution {
    public int findUnique(int[] arr) {
        int xor=0;
        for(int ele:arr){
            xor=xor^ele;
        }
        return xor;
    }
}