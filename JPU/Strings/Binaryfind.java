import java.lang.*;
import java.util.Scanner;

 public class Binaryfind
 {
    public static void main(String []args)
    {
        System.out.println("Enter Binary no. :  ");
        Scanner sc1=new Scanner(System.in);
        int b=sc1.nextInt();
        
        String str=b+""; 
        /*u can use "String str=String.valueOf(b);" aslo*/
        System.out.println(str.matches("[10]+"));

        /*int b=100110010;
        String str=String.valueOf(b);
        System.out.println(str.matches("[01]+"));*/

        System.out.println("Enter Hexdecimal no. :  ");
        Scanner sc2=new Scanner(System.in);
        String Hexa=sc2.nextLine();
        
        String str1=Hexa+""; 
        /*u can use "String str=String.valueOf(b);" aslo*/
        System.out.println(str1.matches("[0-9A-F]*"));

        System.out.println("Enter Date no. :  ");
        Scanner sc3=new Scanner(System.in);
        String Date=sc3.nextLine();
        
        String str3=Date+""; 
        /*u can use "String str=String.valueOf(b);" aslo*/
        System.out.println(str3.matches("[0-3][0-9]/[0-1][0-9]/[0-9]{4}"));
    }
 }
/*String regex = "^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/\\d{4}$";
  NOT allow an invalid date like 39/12/1994 — even though it looks formatted correctly.

🔍 Breakdown of the Regex:
✅ ^(0[1-9]|[12][0-9]|3[01])
This is for the day:

0[1-9] = 01 to 09

[12][0-9] = 10 to 29

3[01] = 30 or 31
✅ Only matches 01–31 — 39 is not allowed.

✅ /(0[1-9]|1[0-2])/
This is for the month:

0[1-9] = Jan (01) to Sep (09)

1[0-2] = Oct (10) to Dec (12)
✅ Only matches 01–12 — 13 or 00 not allowed.

✅ \\d{4}
Matches any 4-digit year like 1994, 2025, etc. */