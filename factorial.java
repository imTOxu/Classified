/*
    Enter the number:
    5
    120
 */
import java.util.*;
class factorial
{
    public static void main(String args[])
    {
        factorial obj = new factorial();
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n=in.nextInt();
        if(n>=0)
            obj.ftl(n);
        else
            System.out.println("Invalid input");
        in.close();
    }
    void ftl(int n)
    {
        int f=1;
        for(int i=1;i<=n;i++)
            f=f*i;
        System.out.println(f);
    }
}