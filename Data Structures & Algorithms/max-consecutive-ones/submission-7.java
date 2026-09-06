class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
      int maxOnes=0,count=0;
      for(int i=0;i<nums.length;i++){
        if(nums[i]==0){
          maxOnes=Math.max(maxOnes,count);
          count=0;
        }else{
          count++;
        }

      }
      return Math.max(maxOnes,count);
    }


}