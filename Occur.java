import java.util.*;
class Occur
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
        int c = 0;
        for(int i=0;i<10;i++)
        {
            if(a[i]==t)
            {
                c++;
            }
        }
        System.out.println("Number of occurrences of "+t+" is = "+c);
    }
}