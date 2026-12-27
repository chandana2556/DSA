class Solution{
    public int LargestElement(int[] nums){
        int max = nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]>max){
                max = nums[i];
            }
        }
        return max;
    }
}
public class Main{
    public static void main(String [] args){
        int [] nums = {2,5,1,4,9};
        Solution solution = new Solution();
        int answer = solution.LargestElement(nums);

        System.out.println("Largest Element: " + answer);
    }
}