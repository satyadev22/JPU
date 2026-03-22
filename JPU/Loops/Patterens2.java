package Patterens2;
import java.lang.*;
//import java.util.*;
public class Patterens2 
{
    public static void main (String[] args)
    {
        for(int i=1; i<=5; i++)
        {
            for(int j=1; j<=5-i; j++)
            {
                System.out.print(j+" ");
            }
            System.out.println();
        }
        int count=0;
        for(int k=1; k<=5; k++)
        {
            for(int l=1; l<=5-k; l++)
            {
                count++;
                System.out.format("%02d ",count);
                //System.out.print(count+" ");
            }
            System.out.println();
        }
    }
}
