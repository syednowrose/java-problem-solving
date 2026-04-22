//package GeeksforGeeks;
//
//class Solution{
//    public boolean armstrong(int n){
//        int temp =n;
//        int copy = temp;
//        int count =0;
//        int sum =0;
//
//        while(n!=0){
//                int seprt = n%10;
//                count++;
//                n=n/10;
//        }
//        while(temp!= 0) {
//            int seprt = temp % 10;
//            sum = sum + (int) Math.pow(seprt, count);
//            temp = temp / 10;
//        }
//
//        return sum == copy;
//
//    }
//}
//public class armstrong_num {
//    public static void main(String[] args) {
//        int n = 154;
//        Solution s = new Solution();
//        System.out.println(s.armstrong(n));
//    }
//}
