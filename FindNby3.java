import java.util.*;
class FindNby3 {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);
        System.out.println("Enter values in array = ");
        int arr[] = new int[10];
        for(int i=0;i<10;i++)
        {
            arr[i] = ob.nextInt();
        }
        int n = arr.length;
        int candidate1 = 0, candidate2 = 0;
        int count1 = 0, count2 = 0;

        for (int num : arr) {
            if (num == candidate1) {
                count1++;
            } else if (num == candidate2) {
                count2++;
            } else if (count1 == 0) {
                candidate1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                candidate2 = num;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }
        count1 = 0;
        count2 = 0;
        for (int num : arr) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
        }
        if (count1 > n / 3) {
            System.out.println("Majority Element (> n/3): " + candidate1);
        }
        if (count2 > n / 3) {
            System.out.println("Majority Element (> n/3): " + candidate2);
        }

        if (count1 <= n / 3 && count2 <= n / 3) {
            System.out.println("No majority element found.");
        }
    }
}