//package GeeksforGeeks_Array;
//
//class Solution{
//    public void seclarge(int[] arr){
//        int fmax = arr[0];
//        int smax = Integer.MIN_VALUE;
//        for(int i=0;i<arr.length;i++){
//            if(arr[i] > fmax){
//                smax = fmax;
//                fmax = arr[i];
//            }
//            else if(arr[i] != fmax && arr[i] < smax){
//                smax = arr[i];
//            }
//        }
//        System.out.println(smax);
//    }
//}
//public class find_2nd_large {
//    public static void main(String[] args) {
//        int[] arr = {2,4,1,3,5};
//        Solution s = new Solution();
//        s.seclarge(arr);
//    }
//}
