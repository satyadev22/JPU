package Diamond;
import java.lang.*;
import java.util.Scanner;

public class Diamond
{
    public static void main(String [] args)
    { 
        while (true) 
       { 
    
        Scanner sc= new Scanner(System.in);
        System.out.print(" Enter N: ");
        int n=sc.nextInt();
        System.out.print(" Enter Symbol: ");
        char c=sc.next().charAt(0);
        // Upper Triangle
        for(int i=1; i<=n; i++)
        {  // 2nd quadrant plane (Top left)
            for(int j=1; j<=n-i; j++)
            {
                System.out.print(" ");
            }
            // 1st quadrant ( Top Right )
            for(int j=1; j<=i*2-1; j++)
            {
                System.out.print(c);
            }
            System.out.println();
        }
        // Lower Trainagle
        for( int i=n-1; i>0; i--)
        {   // 3rd Quadrant ( Bottom Left )
            for( int j=1; j<=n-i; j++)
            {
                System.out.print(" ");
            }
            // 4th Quadrant ( Bottom Right )
            for ( int j=1; j<=i*2-1; j++)
            {
                System.out.print(c);
            }
            System.out.println();
        }

    }
    }
}
