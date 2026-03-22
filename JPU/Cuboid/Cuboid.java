import java.lang.*;
import java.util.Scanner;

class Cuboid
{
    public static void main(String []args)
    {
        int height, base, Length, Volume, Area;
        System.out.println("Enter the Dimenssion Lengths or side of the Cuboid ");
        Scanner sc =new Scanner(System.in);
        height = sc.nextInt();
        base = sc.nextInt();
        Length =sc.nextInt();
        Volume = height*Length*base;
        Area = 2*(Length*height+height*base+base*Length);
        System.out.println ("Area: "+Area+" Volume: "+Volume);
        sc.close();
    }
}