class Solution {
    public boolean hasDuplicate(int[] nums) {
 int N = nums.length;
 Arrays.sort(nums);
 for(int i=1;i<=N-1;i++){
    if(nums[i] == nums[i-1]){
        return true;
    }
 }
 return false;   }
}
