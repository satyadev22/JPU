package Loops5_RevPalind;
import java.lang.*;
import java.util.Scanner;

public class Loops5_RevPalind
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Sir Please Enter Number");
        int n=sc.nextInt();
     //4.) Reverse the number
        int n1=n;
        int r, rev=0;
        while(n1>0)
        {
            r=n1%10; //to get last digit
            rev=rev*10+r; //rev by multiplying 10
            n1=n1/10; // remove last digit
        }
        System.out.println(rev);
     //5.) palindrome number
        if(rev==n)
        {
            System.out.println("sir Number is Palindrome");
        }
        else
        {System.out.println("Sir Given no. is not a palindrom number");}
    }
}
/*
 4.) Reverse the number (while loop work flow)
| Iteration | n1   | r (n1 % 10) | rev = rev × 10 + r  |
| --------- | ---- | ----------- | ------------------- |
| 1         | 1234 | 4           | 0 × 10 + 4 = 4      |
| 2         | 123  | 3           | 4 × 10 + 3 = 43     |
| 3         | 12   | 2           | 43 × 10 + 2 = 432   |
| 4         | 1    | 1           | 432 × 10 + 1 = 4321 |
 */