package GeeksforGeeks_Array;

class Solution{
    public void equal(int[] n1 , int[]n2){
        int i=0;
        while(i<n1.length){
            if(n1[i]==n2[i]){
                continue;
            }
            else{
                System.out.println("arrays are not equal");
                break;
            }

        }
        System.out.println("equal");
    }
}
public class find_2arraysequal {
    public static void main(String[] args) {
        int[] n1={1,2,3,4};
        int[] n2={1,2,3,4};
        Solution s = new Solution();
        s.equal(n1,n1);
    }
}
