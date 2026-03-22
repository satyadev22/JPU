package Loops1_WhiledoWhile;
import java.lang.*;

public class Loops1_WhiledoWhile 
{
    public static void main (String []args)
    /*{
        int i=1;
        while(i<100)
        {
            System.out.println(i);
            i=i*2;
            //System.out.println(i);
        }
    }*/
    {
       /*  int i=1;
        do
        {
            
            System.out.println(i);
            i=i*2;
            System.out.println(i);
        }
        while(i<100);
        */
        /*int i=1;
        {
            while(true)
            {
                System.out.println(i);
                i++;
                System.out.println(i);
            }
        }*/
        /*byte b=1;
        while(true)
        {
            System.out.println(b);
            b++;
        }
        */
        byte i=1;
        if(true)
        {
            System.out.println(i);
            i++;
            System.out.println(i);
        }
        else
            System.out.println("Bye");
    
    }
}



/*
| Feature              | `while` loop                    | `do-while` loop           |
| -------------------- | ------------------------------- | ------------------------- |
| Condition check      | Before the loop starts          | After the loop body       |
| Minimum execution    | 0 times (if condition is false) | At least 1 time           |
| Syntax ends with `;` | No                              | Yes (`while(condition);`) |
*/