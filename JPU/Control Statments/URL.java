package URL;
import java.lang.*;
import java.util.Scanner;

class URL
{
    public static void main(String [] args)
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter URL");
        String url=sc.nextLine();
        String Protocal=url.substring(0,url.indexOf(":"));
        if(Protocal.equalsIgnoreCase("https"))
        {
        System.out.println("it is a Hyper text secure link");
        }
        else if(Protocal.equals("ftp"))
        {System.out.println("it ia ftp link");}
       
        String type=url.substring(url.lastIndexOf(".")+1);
        if (type.equals("com"))
        { System.out.println("Commmerial"); }
        else if(type.equals("org"))
        { System.out.println("Organization"); }
        else if(type.equals("net"))
        { System.out.println("Network"); }



    
    }
}