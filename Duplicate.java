import java.util.*;
class Duplicate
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
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0;i<10;i++)
        {
            if(map.containsKey(a[i]))
            {
                System.out.println("Duplicate number is = "+a[i]);
            }
            else
            {
                map.put(a[i], 1);
            }
        }
    }
}