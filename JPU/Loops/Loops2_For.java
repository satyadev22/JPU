package Loops2_For;
import java.lang.*;

public class Loops2_For
{
    public static void main (String [] args)
    {
       for (int i=123; i>=-124; i--)
        {
            System.out.println(i);
        }
        // Second loop: i from 1 to 10, j doubles every time
        //nextLine();
        System.out.println();
        for (int i=1, j=1; i<=10 || j<=10; i++, j=j*2)
        {System.out.println(i+"   "+j);}
        System.out.println();
        for (int i=1, j=1; i<=10 && j<=10; i++, j=j*2)
        {System.out.println(i+"   "+j);}
    }
}
//package Loops2_For;
/*public class Loops2_For 
{
    public static void main(String [] args)
    {
        for(int i=0; i<=100; i++)
        {
            System.out.println(i);
            //for (int i=0; i>0; i--)
        }
    }
}*/