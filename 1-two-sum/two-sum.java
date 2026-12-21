class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] arr=new int[2];
        for(int i=0;i<nums.length;i++){
             for(int j=0;j<nums.length-i-1;j++){
            if((nums[nums.length-i-1]+nums[j])==target){
                arr[0]=j;
                arr[1]=nums.length-i-1;
                break;
            }
        }
        }
        return arr;
    }
}