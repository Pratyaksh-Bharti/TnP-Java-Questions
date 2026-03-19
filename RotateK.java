import java.util.*;
class RotateK 
{
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);
        System.out.println("Enter values in array = ");
        int arr[] = new int[10];
        for(int i=0;i<10;i++)
        {
            arr[i] = ob.nextInt();
        }
        System.out.println("Enter number of rotations (k) = ");
        int k = ob.nextInt();
        int n = arr.length;
        for (int i = 0; i < k; i++) 
        {
            int temp = arr[n - 1]; 
            for (int j = n - 1; j > 0; j--)
            {
                arr[j] = arr[j - 1];
            }
            arr[0] = temp;
        }
        System.out.print("Rotated Array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}