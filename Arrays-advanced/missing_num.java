//package GeeksforGeeks_Array;
//
//class Solution{
//    public int missing(int[] n){
//        int sum =0;
//        int missing=0;
//        int n1 = n.length + 1;
//        int current = n1*(n1+1)/2;
//        for(int i=0;i<n.length;i++){
//            sum = sum + n[i];
//        }
//        missing = current - sum;
//        return missing;
//    }
//}
//public class missing_num {
//    public static void main(String[] args) {
//        int[] n ={1,2,4,5};
//        Solution s = new Solution();
//        System.out.println(s.missing(n));
//    }
//}
