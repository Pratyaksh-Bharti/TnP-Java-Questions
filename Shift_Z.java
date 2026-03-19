import java.util.*;
class Shift_Z
{
    public static void main(String[] args)
    {
        Scanner ob = new Scanner(System.in);
        System.out.print("Enter limit = ");
        int n=ob.nextInt();
        System.out.println("Enter values in array = ");
        int arr[] = new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i] = ob.nextInt();
        }
        int n1 = arr.length;
        int[] temp = new int[n];
        int j = 0;
        for(int i = 0; i < n1; i++)
        {
            if(arr[i] != 0)
                temp[j++] = arr[i];
        }
        while(j < n1)
        {
            temp[j++] = 0;
        }
        for(int i = 0; i < n1; i++)
        { 
            arr[i] = temp[i];
        }
        System.out.println("Array after shifting zeros to end = ");
        for(int i=0;i<n;i++)        {
            System.out.print(arr[i]+" ");
        }
    }
}