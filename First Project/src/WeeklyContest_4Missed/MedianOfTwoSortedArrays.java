package WeeklyContest_4Missed;

public class MedianOfTwoSortedArrays {
    public static void main(String[] args) {
        int k=5;
        int[] arr={2,3,4,7,11};
//        int[] temp=new int[arr[arr.length-1]];
//        for (int i=1;i<arr[arr.length-1];i++) temp[i]=i;
//        for (int i=1;i<temp.length;i++) {
//            boolean check=false;
//            int low=0,high=arr.length-1;
//            while (low<=high) {
//                int mid=low+(high-low)/2;
//                if (arr[mid]==temp[i]) {
//                    check=true;
//                    break;
//                } else if (arr[mid]<temp[i]) low=mid+1;
//                else high=mid-1;
//            }
//            if (!check) k--;
//            if (k==0) {
//                System.out.println(i);
//                break;
//            }
//        }

        int i=1;
        while (k!=0) {
            System.out.println(i);
            boolean check=true;
            int low=i,hi=arr.length-1;
            while (low<=hi) {
                int mid=low+(hi-low)/2;
                if (arr[mid]==i) {
                    check=false;
                    break;
                } else if (arr[mid]>i) hi=mid-1;
                else low=mid+1;
            }
            if (check) k--;
            if (k!=0) i++;
        }
        if (k!=0) System.out.println(i+k);
        else System.out.println(i);
    }
}
