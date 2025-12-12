package BasicSorting;

public class CheckIfArrayIsSorted {
    public static void main(String[] args) {
        int[] arr = {1, 2, 9, 6, 7, 8};
        int n = arr.length;
        boolean check = true; //true means sorted
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                check=false; //false means unsorted
                break;
            }
        }
        if (check) System.out.println(">The given array is sorted.");
        else System.out.println(">The given array is not sorted.");
    }
}