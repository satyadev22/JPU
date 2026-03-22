package Loops7_Fibonoci;
import java.lang.*;
import java.util.Scanner;

public class Loops7_Fibonoci 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a,d,n");
        /*int a=sc.nextInt();
        int r=sc.nextInt();
        int n=sc.nextInt();/* */
        //1.) AP Sereies by chatGPT
        /*int term=a, sum=0;
        for(int i=0; i<n; i++)
        {
            term = a+i*d;
            sum +=term; // sum= sum + term;
        
            System.out.print(term+", ");
            
        } */
       // AP Sereies by Udmey
        /*int term=a;
        for(int i=0; i<n; i++)
        {
            System.out.println(term+(", "));
            term =term +d;
        }*/
        // AP Series using While loop
        /*int term=a, sum=0, i=1;
        while(i<=n)
        {
            sum =sum+ term;
            System.out.print(term+", ");
            term = term +d;
            i++;
        }*/
        //2.) GP Series by udmey
        /*int term=a;
        for(int i=0; i<n; i++)
        {
            System.out.print(term+", ");
            term =term*r;
        }*/
        //3.) Fibonacci
        System.out.println(" enter no.of terms for Fibonacci");
        int n= sc.nextInt();
        int sum, t1=0, t2=1;
       // System.out.println(t1+", ");
        for (int i=0; i<n-2; i++) // already 2 terms will be printed
        { 
            sum= t1 + t2;
            System.out.print(t1+", "+sum+", ");
            t1=t2;
            t2=sum;
        }
        

    }
}