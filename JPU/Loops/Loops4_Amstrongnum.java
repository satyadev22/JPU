package Loops4_Amstrongnum;
import java.lang.*;
import java.util.Scanner;

public class Loops4_Amstrongnum
{

    public static void main(String[] args) 
    
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Sir Please Enter the No.");
        int n=sc.nextInt();
    //1.) Display digits in a num
        int n1=n;
        int r;
        while(n1>0)
            {
                r=n1%10; //get the last digit from once place
                n1=n1/10; //remove last digit
                System.out.println(r);
            }
    
    //2.) No.of Digits
    int n2=n;  
    int count=0;
        while(n2>0)
            {
                n2=n2/10;
                count++;
            }
        System.out.println("No.of digits="+count);
        
    //3.) Amstrong num
        int r1, sum=0, m=n;
        while(n>0)
        {
            r1=n%10; //to get the last digit
            sum=sum+r1*r1*r1;
            n=n/10; //remove last digit
        }
        System.out.println(sum);
        if(m==sum)
        {System.out.println("Sir Given number is perfectly Amstrong number");}
        else
        {System.out.println("Sir Given number is not perfectly Amstrong number\nPlease Enter Another Number");}

    }
}
/*
1.) Display digits in a num (while loop work flow)
| Step | Current `n` | int r= `n % 10` (Last Digit) | Print(r) | New `n = n / 10` |
| ---- | ----------- | -----------------------------| ---------| ---------------- |
| 1    | 259         | 9                            | 9        | 25               |
| 2    | 25          | 5                            | 5        | 2                |
| 3    | 2           | 2                            | 2        | 0                |
| 4    | 0           | —                            | —        | Loop Ends        |
*/
/*
2.) No.of Digits (while loop work flow)
| Step | Current `n` | `n / 10` → New `n` | Count     |
| ---- | ----------- | ------------------ | --------- |
| 1    | 259         | 25                 | 1         |
| 2    | 25          | 2                  | 2         |
| 3    | 2           | 0                  | 3         |
| 4    | 0           | —                  | Loop Ends |*/
/*
3.) Amstrong num while loop work flow
| Step | Current `copy2` | `r = copy2 % 10` | `sum += r³`       | New `copy2 = copy2 / 10` |
| ---- | --------------- | ---------------- | ----------------- | ------------------------ |
| 1    | 153             | 3                | 27                | 15                       |
| 2    | 15              | 5                | 27 + 125 = 152    | 1                        |
| 3    | 1               | 1                | 152 + 1 = **153** | 0 → loop ends            |
*/