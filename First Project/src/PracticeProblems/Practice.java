package PracticeProblems;

class Animal {
    public void m1(Animal a) {
        System.out.println(">PracticeProblems.Animal version...");
    }
    public void m1(Monkey m) {
        System.out.println(">PracticeProblems.Monkey version...");
    }
}

class Monkey extends Animal{
    public void m2(Animal a) {
        System.out.println(">Inside PracticeProblems.Monkey , animal version...");
    }
    public void m2(Monkey m) {
        System.out.println(">Inside PracticeProblems.Monkey , monkey version...");
    }
}

class Practice {
    public static void main(String[] args) {
//        int[][] arr={{1,2,2,11,21},{3,0,24,21,9},{6,10,7,0,-8},{8,4,19,3,99}};
//        int m= arr.length,n=arr[0].length;
//        for (int i=1;i<m;i++) {
//            for (int j=1;j<n;j++) {
//                if (arr[i][j]==0) {
//                    arr[0][j]=0;
//                    arr[i][0]=0;
//                }
//            }
//        }
//        // set 0 marked column to zero
//        for (int i=1;i<m;i++) {
//            if (arr[i][0]==0) {
//                for (int j=1;j<n;j++) {
//                    arr[i][j]=0;
//                }
//            }
//        }
//        // set 0 marked row  to zero
//        for (int j=1;j<n;j++) {
//            if (arr[0][j]==0) {
//                for (int i=1;i<m;i++) {
//                    arr[i][j]=0;
//                }
//            }
//        }
//
//        for (int[] array:arr) {
//            for (int ele:array) {
//                System.out.print(ele+" ");
//            }
//            System.out.println();
//        String s="aaaabbcddeffg";
//        StringBuilder arr=new StringBuilder();
//        int i=0,j=0;
//        while (j<s.length()) {
//            if (s.charAt(i)==s.charAt(j)) j++;
//            else {
//                arr.append(s.charAt(i));
//                if (j-i>1) {
//                    arr.append(j-i);
//                } i=j;
//            }
//        }
//        arr.append(s.charAt(i));
//        if (j-i>1) {
//            arr.append(j-i);
//        }
//        System.out.println(arr);


//        int[] arr={10,20,30,30,40,50,60,70};
//        int target=25;
//        int idx=arr.length;
//        int low=0,hi=arr.length-1;
//        while (low<=hi) {
//            int mid=low+(hi-low)/2;
//            if (arr[mid]>=target) {
//                idx=Math.min(idx,mid);
//                hi=mid-1;
//            } else low=mid+1;
//        }
//        System.out.println(idx);

//        int[] arr={10,10,20,20,20,20,20,30,30,30,40,40};
//        int target=20;
//        int low=0,hi=arr.length-1;
//        int fp=0;
//        while (low<=hi) {
//            int mid=low+(hi-low)/2;
//            if (arr[mid]==target) {
//                if (mid!=0 && arr[mid]==arr[mid-1]) hi=mid-1;
//                else {
//                    fp=mid;break;
//                }
//            } else if (arr[mid]<target) low=mid+1;
//            else if (arr[mid]>target) hi=mid-1;
//        }
//        System.out.println(fp);
//        low=0;hi=arr.length-1;
//        int lp=0;
//        while (low<=hi) {
//            int mid=low+(hi-low)/2;
//            if (arr[mid]==target) {
//                if (mid!=arr.length-1 && arr[mid]==arr[mid+1]) low=mid+1;
//                else {
//                    lp=mid;
//                    break;
//                }
//            } else if (arr[mid]<target) low=mid+1;
//            else if (arr[mid]>target) hi=mid-1;
//        }
//        System.out.println(lp);
        Animal m;
        m=new Monkey();
//        m.m2(m); --------->Doubt
        Animal a=new Animal();
        a.m1(m);

    }
}
