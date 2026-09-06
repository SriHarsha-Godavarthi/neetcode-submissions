class Solution {
    public int removeElement(int[] nums, int val) {
        int left=0,right=nums.length-1,k=0;
        if(left==right&&nums[left]==val){
            return 0;
        }
        while(left<=right){
            if(nums[left]==val){
                nums[left]=nums[right];
                nums[right]=val;
                k++;
                right--;
            }else{
                left++;
            }

        }
        // for(int n: nums){
        //     System.out.println(n);
        // }
        System.out.println(k);
        return nums.length-k;
    }
}