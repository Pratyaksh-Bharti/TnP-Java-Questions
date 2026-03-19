import java.util.*;

public class NoSpaceMerge {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of first array: ");
        int n = sc.nextInt();
        int[] arr1 = new int[n];

        System.out.println("Enter elements of first sorted array:");
        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter size of second array: ");
        int m = sc.nextInt();
        int[] arr2 = new int[m];

        System.out.println("Enter elements of second sorted array:");
        for (int i = 0; i < m; i++) {
            arr2[i] = sc.nextInt();
        }

        int gap = (int) Math.ceil((n + m) / 2.0);

        while (gap > 0) {
            int i = 0;
            int j = gap;

            while (j < (n + m)) {

                int a, b;

                if (i < n) a = arr1[i];
                else a = arr2[i - n];

                if (j < n) b = arr1[j];
                else b = arr2[j - n];

                if (a > b) {
                    if (i < n && j < n) {
                        int temp = arr1[i];
                        arr1[i] = arr1[j];
                        arr1[j] = temp;
                    } else if (i < n && j >= n) {
                        int temp = arr1[i];
                        arr1[i] = arr2[j - n];
                        arr2[j - n] = temp;
                    } else {
                        int temp = arr2[i - n];
                        arr2[i - n] = arr2[j - n];
                        arr2[j - n] = temp;
                    }
                }

                i++;
                j++;
            }

            if (gap == 1) break;
            gap = (int) Math.ceil(gap / 2.0);
        }

        System.out.println("Merged arrays:");
        for (int x : arr1) System.out.print(x + " ");
        for (int x : arr2) System.out.print(x + " ");
    }
}