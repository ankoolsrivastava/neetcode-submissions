class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        int candidate=0;
        int count=0;
        for(int i=0;i<n;i++){
            if(count==0){
                candidate=nums[i];
            }
            if(candidate==nums[i]){
                count++;
            }else{
                count--;
            }
        }
        for(int num:nums){
            if(num==candidate){
                count++;
            }
        }
        return count > nums.length / 2 ? candidate : -1; 
    }
}