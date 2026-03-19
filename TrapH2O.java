import java.util.*;
public class TrapH2O
{
    public static void main(String[] args)
    {
        Scanner ob = new Scanner(System.in);
        System.out.print("Enter limit = ");
        int n=ob.nextInt();
        System.out.println("Enter values in array = ");
        int a[] = new int[n];
        for(int i=0;i<n;i++)
        {
            a[i] = ob.nextInt();
        }
        int lmb [] = new int[n];
        lmb[0] = a[0];
        for(int i=1;i<n;i++)
        {
            lmb[i] = Math.max(a[i],lmb[i-1]);
        }
        int rmb [] = new int[n];
        rmb[n-1] =a[n-1];
        for(int i=n-2;i>=0;i--)
        {
            rmb[i] = Math.max(a[i],rmb[i+1]);
        }
        int t = 0;
        for(int i=1;i<n;i++)
        {
            int m = Math.min(lmb[i],rmb[i]);
            t = t+(m-a[i]);
        }
        System.out.println("Trapped rainwater = "+t);
    }
}