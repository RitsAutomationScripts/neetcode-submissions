class Solution {
    public int longestConsecutive(int[] nums) {
            Set<Integer> set = new HashSet<>();
            for(int i: nums){
                set.add(i);
            }
            int count =0;
            int longest = 0;
        for(int i =0;i< nums.length; i++){
            count =1;
                if(!set.contains(nums[i]-1)){
                        int number = nums[i];
                        while(set.contains(number +1 )){
                                count++;
                                number+=1;
                        }
                }
                longest = Math.max(longest,count);
                
        }
        return longest;
        
    }
}
