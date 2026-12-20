package Ch26PrefixSum;

public class RunnigSumOfAnArrayLeet1480 {
    public int[] runningSum(int[] nums){
        int n = nums.length;
        int[] pre = new int[n];
        pre[0] = nums[0];
        for (int i = 1; i < n; i++) {
            pre[i] = nums[i] + pre[i-1];
        }
        return pre;
    }
}
