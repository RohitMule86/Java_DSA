//package Ch13Recursion;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class subsetsOfIntegers {
//    //Solve this on Leetcode 78
//    static List<List<Integer>> arr;
//
//    public void helper(int i, int[] nums, ArrayList<Integer> ans){
//        if (i==nums.length()){
//            //System.out.print(ans);
//            arr.add(ans);
//            return;
//        }
//        ArrayList<Integer> list = new ArrayList<>();
//        for (int j = 0; j < ans.size(); j++) {
//            list.add(ans.get(j));
//        }
//        helper(i+1,nums,list); //not take
//        list.add(nums(i));
//        helper(i+1,nums,list); //take
//
//    }
//
//    public List<List<Integer>> subsets(int[] nums){
//        arr = new ArrayList<>();
//        ArrayList<Integer> ans = new ArrayList<>();
//        helper(0,nums,ans);
//        return arr;
//    }
//}
