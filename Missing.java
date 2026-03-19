import java.util.*;
class Missing
{
    public static void main(String[] args)
    {
        Scanner ob = new Scanner(System.in);
        System.out.println("Enter values in array = ");
        int a[] = new int[6];
        for(int i=0;i<5;i++)
        {
            a[i] = ob.nextInt();
        }
        int c =a[0];
        for(int i=0;i<5;i++)
        {
            if(a[i]==c)
            {
                c++;
            }
            else
            {
                break;
            }
        }
        System.out.println("Missing number is = "+c);
    }
}