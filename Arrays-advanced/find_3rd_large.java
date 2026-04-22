//package GeeksforGeeks_Array;
//
//class Solution{
//    public void thirdlarge(int[] arr){
//        int fmax = arr[0];
//        int smax = Integer.MAX_VALUE;
//        int tmax = Integer.MIN_VALUE;
//
//        for(int i =0;i<arr.length;i++){
//            if(arr[i]<fmax){
//                tmax = smax;
//                smax = fmax;
//                fmax = arr[i];
//            }
//            else if(fmax != arr[i] && arr[i] < smax){
//                tmax = smax;
//                smax = arr[i];
//            }
//            else if(smax!=arr[i] && fmax != arr[i] && arr[i] < tmax){
//                tmax = arr[i];
//            }
//        }
//        System.out.println(tmax);
//    }
//}
//public class find_3rd_large {
//    public static void main(String[] args) {
//        int[] arr = {2,5,1,4,6};
//        Solution s = new Solution();
//        s.thirdlarge(arr);
//   }
//}
