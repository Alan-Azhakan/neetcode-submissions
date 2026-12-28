class Solution {
    public int[] getConcatenation(int[] nums) {
        int n= nums.length,i;
        int m=2*n;
        int[] arr= new int[m];
        for(i=0;i<m;i++){
            arr[i]=nums[i%n];
        }
        return arr;
    }
}