class Solution {
    public boolean hasDuplicate(int[] nums) {
        int c=nums.length;
         for(int i=0;i<c;i++){
            for(int j=i+1;j<c;j++){
                if(nums[i]==nums[j]){
                    return true;
                }
            }
         }
         return false;
    }
}