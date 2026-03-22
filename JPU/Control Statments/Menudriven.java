package Menudriven;
import java.lang.*;
import java.util.Scanner;

public class Menudriven 
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Menu");
        System.out.println("===");
        System.out.println("ADD");
        System.out.println("SUB");
        System.out.println("MUL");
        System.out.println("DIV");
        System.out.println("EXIT");
        System.out.println("ENTER TWO NUMBERS: ");
        int x=sc.nextInt();
        int y=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Option in wrods ");
        String Option=sc.nextLine();
        Option =Option.toUpperCase();

        switch(Option)
        {
            case "ADD": System.out.println("Sum is "+(x+y));
            break;
            case "SUB": 
            {
                System.out.println("Aboslute Diff is "+Math.abs(x-y));
                System.out.println("Diff is "+(x-y));
            }
            break;
            case "MUL": System.out.println("Product is "+(x*y));
            break;
            case "DIV": System.out.println("division of these Num"+((float)x/y));
            break;
            case "EXIT": System.out.println("Exiting the program");
            break;
            default :System.out.println("Press key as per given menu");
        }
    }
}