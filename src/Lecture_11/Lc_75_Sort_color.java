package Lecture_11;

public class Lc_75_Sort_color {
    public static void main(String[] args) {
        int[] arr = {2, 0, 2, 1, 1, 0};
        Sort(arr);
        for (int j = 0; j < arr.length; j++) {
            System.out.print(arr[j] + " ");
        }
    }
    public static void Sort(int[] arr) {
        int zero = 0;
        int two = arr.length - 1;
        int i = 0;
        while (i <= two) {
            if (arr[i] == 0) {
                int temp = arr[i];
                arr[i] = arr[zero];
                arr[zero] = temp;
                i++;
                zero++;
            } else if (arr[i] == 2) {
                int temp = arr[i];
                arr[i] = arr[two];
                arr[two] = temp;
                two--;
            } else {
                i++;
            }
        }
    }
}

