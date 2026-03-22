package Patterns2;
import java.lang.*;

public class Patterns2
{
    public static void main(String []args)
    {
        for(int i=1; i<=5; i++)
        {
            for(int j=1; j<=i; j++) // for triangle use j<=i
            {
                //System.out.print(j+" ");
                System.out.print("*");
                //System.out.print("_");
            }
            System.out.println();
        }
        System.out.println("\n\n"); // for 3 line space
        int count=0;
        for(int k=1; k<=5; k++)
        {
            for(int l=1; l<=k; l++)
            {
                count++;
                //System.out.print(count+" ");  
                System.out.format("%02d ",count);
                //System.out.print(count+"*");
            }
            System.out.println();
        }
        
    }
}