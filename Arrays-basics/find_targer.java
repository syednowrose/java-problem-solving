//package Arrays;
//
//class Solution{
//    public int[] find(int[] a,int target){
//        for(int i = 0; i< a.length; i++) {
//            for (int j = i + 1; j < a.length; j++) {
//                if (a[i] + a[i + 1] == target) {
//                    return new int[]{i, j};
//                }
//            }
//        }
//        return new int[]{-1,-1} ;
//    }
//}
//
//class  Main{
//    public static void main(String[] args) {
//        int[] a = { 2,7,11,15};
//        int target = 9;
//        Solution s = new Solution();
//        int[] result=(s.find(a,target));
//        System.out.println("[" +result[0] +","+result[1]+"]");
//    }
//}
