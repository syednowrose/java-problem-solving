//package Arrays;
////left rotate
//public class rotate {
//    public static void main(String[] args) {
//        int[] n = {1, 2, 3, 4, 5, 6};
//        int temp = n[n.length-1];
//
//        for (int i = n.length-1; i > 0; i--) {
//            n[i] = n[i-1];
//        }
//        n[0]=temp;
//
//        for(int i=0;i<n.length;i++){
//            System.out.println(n[i]);
//        }
//    }
//}

// right rotate

//public class rotate {
//    public static void main(String[] args) {
//        int[] n = {1, 2, 3, 4, 5, 6};
//
//        int temp = n[0];
//
//        for (int i = 0; i < n.length-1; i++) {
//            n[i] = n[i + 1];
//        }
//
//        n[n.length - 1] = temp;
//
//        for (int i = 0; i < n.length; i++) {
//            System.out.println(n[i]);
//        }
//    }
//}

 //rotate an array at 3 position

//public class rotate {
//    public static void main(String[] args) {
//        int[] n = {1, 2, 3, 4, 5, 6};
//        int position = 3;
//
//        int[] result = new int[n.length];
//        int index = 0;
//
//        for (int i = position; i < n.length; i++) {
//            result[index++] = n[i];
//        }
//
//        for (int i = 0; i < position; i++) {
//            result[index++] = n[i];
//        }
//
//        for (int i = 0; i < result.length; i++) {
//            System.out.println(result[i]);
//        }
//    }
//}

