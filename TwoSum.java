import java.util.*;
class TwoSum
{
    public static void main(String[] args)
    {
        Scanner ob = new Scanner(System.in);
        System.out.println("Enter values in array = ");
        int a[] = new int[10];
        for(int i=0;i<10;i++)
        {
            a[i] = ob.nextInt();
        }
        System.out.print("Enter target value = ");
        int t = ob.nextInt();
        for(int i=0;i<10;i++)
        {
            for(int j=i+1;j<10;j++)
            {
                if(a[i]+a[j]==t)
                {
                    System.out.println("Two sum pair is "+a[i]+" and "+a[j]);
                }
            }
        }
    }
}