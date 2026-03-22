package CSSC1;
import java.lang.*;
import java.util.Scanner;

public class CSSC1
{
    public static void main(String  []args)
    {
        System.out.println("Enter any number ");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        {// ikkada brackets emi avasaram ledhu but next problem lo malli scanner object use cheyadam endukule ani teeskoledhu//
            if (a%2==0)
            {
                System.out.println("given number a ="+a+" is a Even no.");
            }
            else /*if(a%2==1)*/
            {
                System.out.println("given number a ="+a+" is a Odd no.");
            }
        }
        //TO find AGE Young or not
        {
            if (a>=14 && a<=55)// for false condition of young use if(a>=14 || a<=55)//
            {
                System.out.println("Young");
            }
            else
            {
                System.out.println("Not a Young");
            }
        }
        //TO find Grade
        {
            System.out.println("Enter Marks m1, m2, m3 Respectively");
            Scanner sc1=new Scanner(System.in);
            int m1=sc1.nextInt();
            int m2=sc1.nextInt();
            int m3=sc1.nextInt();
            if(m1> 100 || m2>100 || m3>100)
            {
                System.out.println("Enter marks out of 100");
            
            }
            else
            {
                int total=m1+m2+m3;
                System.out.println("Total Marks= "+total);
                double avg= total/3.0;
                double per=(total/300.0)*100;
                
                if (per>=70)
                {
                    System.out.println("Grade A");
                }
                else if(per>=60 && per<70)
                {
                System.out.println("Grade B");
                }
                else if(per>=50 && per<60)
                {
                System.out.println("Grade c");
                }
                else if(per>=40 && per<50)
                {
                    System.out.println("Grade D");
                }
                else if(per<=35 && per<40)
                {
                    System.out.println("Grade E");
                }
                else if(per<35)
                {
                    System.out.println("Grade F"); 
                }
            
            }
        }    
    }
}