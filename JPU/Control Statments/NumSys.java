package NumSys;
import java.lang.*;
import java.util.Scanner;
public class NumSys
{
    public static void main (String []args)
    {
        String num;
        Scanner sc =new Scanner(System.in);
        System.out.println("ENter number");
        num =sc.nextLine();
        
        if(num.matches("[01]+"))
        {
            System.out.println("Binary Radix=2");
        }
        else if(num.matches("[0-7]+"))
        {
            System.out.println("Octal radix=8");
        }
        else if(num.matches("[0-9]+"))
        {
            System.out.println("Decimal Radix= 10");
        }
        else if(num.matches("[0-9a-fA-F]+"))
        {
            System.out.println("Hexa decimal Radix=8");
        }
        else
        {
            System.out.println("Invalid number");
        }
    }

}