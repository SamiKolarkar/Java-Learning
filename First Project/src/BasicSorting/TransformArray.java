package BasicSorting;

public class TransformArray {
    public static void main(String[] args) {
        int[] arr={54,11,28,47,91,63};
        //Method-1
//        int[] nums={54,11,28,47,91,63};
//        for (int i=1;i<=nums.length-1;i++) {
//            for (int j=i;j>=1;j--) {
//                if (nums[j-1]>nums[j]) {
//                    int temp=nums[j];
//                    nums[j]=nums[j-1];
//                    nums[j-1]=temp;
//                }
//            }
//        }
//        for (int ele:arr) System.out.print(ele+" ");
//        System.out.println();
//        for (int i=0;i<nums.length;i++) {
//            for (int j=0;j<arr.length;j++) {
//                if (nums[i]==arr[j]) arr[j]=i;
//            }
//        }


        //Method-2
//        int[] nums=new int[arr.length];
//        int k=0;
//        for (int i=0;i<arr.length;i++) {
//            int mn=Integer.MAX_VALUE;
//            int mindx=-1;
//            for (int j=0;j< arr.length;j++) {
//                if (arr[j]!=0 && arr[j]<mn) {
//                    mn =arr[j];
//                    mindx=j;
//                }
//            }
//            nums[mindx] = k;
//            arr[mindx] = 0;
//            k++;
//        }
//        for (int ele:nums) System.out.print(ele+" ");


        //Method-3
        int k=0;
        for (int i=0;i<arr.length;i++) {
            int mn=Integer.MAX_VALUE;
            int mindx=-1;
            for (int j=0;j< arr.length;j++) {
                if (arr[j]>0 && arr[j]<mn) {
                    mn =arr[j];
                    mindx=j;
                }
            }
            arr[mindx]=k;
            k--;
        }
        for (int i=0;i<arr.length;i++) arr[i]*=-1;
        for (int ele:arr) System.out.print(ele+" ");
    }
}
