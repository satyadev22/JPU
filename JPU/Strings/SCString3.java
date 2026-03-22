package SCStrings3;
import java.lang.*;
import java.util.Scanner;
class SCStrings3
{
    public static void main(String [] args)
    {
        /*System.out.println("Enter String; ");
        Scanner sc= new Scanner(System.in);
        String str1=sc.nextLine();
        System.out.println(str1.replaceAll("[^a-zA-Z0-9]*",""));*/

        String str2= "Hello, World! adsf adadsd add adadad";
        String str3=str2.trim();
        System.out.println(str3.replaceAll("\\s+","")); // for no.of letters//
    
        String Words[]=str2.split("\\s+"); 
        System.out.println(Words.length);//for no. of words//
        String str4=str3.replaceAll("\\s+",""); // for no.of letters//
        System.out.println(str4.length());
    }
}
