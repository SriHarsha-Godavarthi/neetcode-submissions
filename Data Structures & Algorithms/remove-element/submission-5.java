class Solution {
    public int removeElement(int[] nums, int val) {
        int left=0,right=nums.length-1,k=0;
        for(int leftt=0;left<=right;left++){
            if(nums[left]==val){
                while(nums[right]==val&&left<right){
                    right--;
                    k++;
                }
                k++;
                int temp=nums[right];
                nums[right]=val;
                nums[left]=temp;
                right--;
            }

        }
        return nums.length-k;
    }
}