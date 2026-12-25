class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int newlen=2*n;
        int ans[]=new int[newlen];
        for(int i=0;i<newlen;i++){
            int a=i%n;
            ans[i]=nums[a];
        }
    return ans;
    }
}