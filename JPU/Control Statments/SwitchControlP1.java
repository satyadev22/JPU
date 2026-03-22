package SwitchControlP1;
import java.lang.*;
import java.util.Scanner;

/*public class SwitchControlP1 
{
    public static void main(String [] args)
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number");
        int daily= sc.nextInt();
        switch(daily)
        {
            case 1: System.out.println("Monday");
            break;
            case 2: System.out.println("Tuseday");
            break;
            case 3: System.out.println("Wednesday");
            break;
            case 4: System.out.println("Thursday");
            break;
            case 5: System.out.println("Friday");
            break;
            case 6: System.out.println("Saturday");
            break;
            case 7: System.out.println("Sunday");
            break;
            default:System.out.println("Invalid day");
        }

    }
}*/

/*Switch Control Statement
The switch statement is used to execute a block of code when a certain condition is met. It is
used to handle multiple conditions. It is similar to if-else statement but it is more efficient
than if-else statement when there are multiple conditions.
*/


/*class SwitchControlp1
{
    public static void main(String []args)
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number");
        int Month= sc.nextInt();
        switch(Month)
        {
            case 1:
            System.out.println("January");
            break;
            case 2:
            System.out.println("February");
            break;
            case 3:System.out.println("March");
            break;
            case 4:System.out.println("April");
            break;
            //\begin{tabular}{|c|c|c|c|c|c|c
                case 5:System.out.println("May");
                break;
                case 6:System.out.println("June");
                break;
                case 7:System.out.println("July");
                break;
                case 8:System.out.println("August");
                break;
                case 9:System.out.println("September");
                break;
                case 10:System.out.println("October");
                break;
                case 11:System.out.println("November");
                break;
                case 12:System.out.println("December");
                break;
                default:System.out.println("Invalid month");
                
        }
    }
}*/

/*public class SwitchControlP1
{
    public static void main(String []args)
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number");
        String num= sc.nextLine();
        switch(num)
        {
            case "1":System.out.println("One");
            break;
            case "2":System.out.println("Two");
            break;
            case "3":System.out.println("Three");
            break;
            case "4":System.out.println("Four");
            break;
            case "5":System.out.println("Five");
            break;
            case "6":System.out.println("Six");
            break;
            case "7":System.out.println("Seven");
            break;
            case "8":System.out.println("Eight");
            break;
            case "9":System.out.println("Nine");
            break;
            case "0":System.out.println("Zero");
            
            default:System.out.println("Invalid Input");
        }
    }
}*/
public class SwitchControlP1
{
    public static void main(String []args)
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a URL");
        String num= sc.nextLine();
        int Len=num.length();
        String ext=num.substring(num.lastIndexOf(".")+1);
        switch(ext)
        {
            case "com":System.out.println("Commercial");
            break;
            case "org":System.out.println("Organization");
            break;
            case "net":System.out.println("Network");
            break;
            case "edu":System.out.println("Education");
            break;
            case "gov":System.out.println("Government");
            break;
            case "in":System.out.println("Naa Bondha");
            break;
            default: System.out.println("Invalid Input");
        }
    }
}