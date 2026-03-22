package Patterns3;
import java.lang.*;
import java.util;

public class Patterns3
{
    public static void main(String [] args)
    {
        for(int i=1; i<=5; i++)
        { 
            for (int j=1; j<=5; j++)
            {
                if(i<=j)
                System.out.print("*"); // after 1x Space *
                else
                System.out.print("-"); //2x Space
            }
            System.out.println();
        }
        System.out.println("\n\n");
        
            for(int k=1; k<=5; k++)
            {
                for( int l=1; l<=5; l++)
                {
                    if (k+l>5)
                    System.out.print("*");
                    else
                    System.out.print("-");
                }
                System.out.println(" ");
            }
        System.out.println("\n\n");
        for(int )
    }
}