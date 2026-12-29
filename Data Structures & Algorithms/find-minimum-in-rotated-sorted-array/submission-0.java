class Solution {
    public int findMin(int[] nums) {
        int minNum = 100;
        for(int num: nums){
            if(minNum > num){
                minNum = num;
            }
        }
        return minNum;
    }
}
