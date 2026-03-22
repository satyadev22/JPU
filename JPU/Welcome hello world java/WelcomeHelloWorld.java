import java.lang.*;
import java.util.*;
 
class WelcomeHelloWorld
 { 
    public static void main(String[] args)
    {
       String name;
       Scanner sc=new Scanner(System.in);
       System.out.println("May I Know Your name: ");
       name=sc.nextLine();
    
       System.out.println("Welcome: "+ name);
     }
}
     