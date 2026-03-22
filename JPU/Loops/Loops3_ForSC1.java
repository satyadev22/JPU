package Loops3_ForSC1;
import java.lang.*;
import java.util.Scanner;

public class Loops3_ForSC1 
{
    public static void main(String [] args)
    {
        int n=5;
        for (int i=1;  i<=10; i++)
        {
           int j=i*n;
        System.out.println(j+" = "+(n)+" x "+i);
        }
        System.out.println();
        System.out.println("Enter a number");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int sum=0;
        for (int i=1; i<=num; i++)
        {
            sum=sum+i;
            
            //(num-1)+(num-2)+(num-3)+...(num-i)+..(num-num)
        }
        System.out.println(sum);
        {
        System.out.println("Enter a number");
        int fact=sc.nextInt();
        int r=1;
        for (int i=fact; i>0; i--)
        {
           r=r*i;
        }
        System.out.println(r);
    }
    }   

    
}