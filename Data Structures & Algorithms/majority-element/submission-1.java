class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        int w=n/2;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            if(!map.containsKey(num)){
               map.put(num,1);
            }else{
                map.put(num, map.getOrDefault(num, 0) + 1);
                if(map.get(num)>w){
                    return num;
                }
            }
        }  return nums[0];      
    }
}