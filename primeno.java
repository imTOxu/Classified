/*
    Prime no. checker...
    Sample Output
    Enter the number:
    17
    Prime Number
 */
import java.util.*;
class primeno
{
    public static void main(String args[])
    {
        primeno obj = new primeno();
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = in.nextInt();
        obj.check(n);
        in.close();
    }
    void check(int n)
    {
        int c=0;
        for(int i=1;i<=n;i++)
        {
            if(n%i==0)
                c++;
        }
        if(c==2)
            System.out.println("Prime Number");
        else
            System.out.println("Not Prime Number");
    }
}