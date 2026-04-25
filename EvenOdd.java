/*
    Even or Odd checker...
    Sample Output
    Enter the number:
    20
    Even
 */
import java.util.*;
class EvenOdd
{
    public static void main(String args[])
    {
        EvenOdd obj = new EvenOdd();
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n=in.nextInt();
        obj.check(n);
        in.close();
    }
    void check(int n)
    {
        if(n%2==0)
            System.out.println("Even");
        else
            System.out.println("Odd");
    }
}