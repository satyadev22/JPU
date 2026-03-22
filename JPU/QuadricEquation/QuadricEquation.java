import java.lang.*;
import java.util.Scanner;

class QuadricEquation
{
    public static void main (String []args)
    {
        int a, b, c;
        double s, r1, r2;
        System.out.println("Enter Coefficents of the equation ");
        Scanner sc=new Scanner(System.in);
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        s =(double)Math.sqrt((b*b) - (4*a*c));
        r1 = (double)((-b+s)/(2*a));
        r2 = (double)((-b-s)/(2*a));
        System.out.println("Roots of the equations are "+r1+"and"+r2);
        sc.close();
        
    }
}