package Patterns1.java;
public class Patterens1
{
    public static void main(String[] args)
    {
        for (int i=1; i<=5; i++)
        {
            for (int j=1; j<=5; j++)
            {
            System.out.print(j+" ");
            }
            System.out.println("");
        }
        System.out.println("\n\n");
        for (int k=1; k<=5; k++)
        {
            for(int l=1; l<=5; l++)
            {
                System.out.print(l+" ");
            }
            System.out.println("");
        }
        System.out.println("\n\n");
        for (int m=1; m<=5; m++)
        {
            for(int n=1; n<=5; n++)
            {
                System.out.print(m+n+" "); // for m*n u can replace here
            }
            System.out.println();
        }
        System.out.println("\n\n");
        int count=0;
        for (int o=1; o<=5; o++)
        {
            for (int p=1; p<=5; p++)
            {
                count++;
                System.out.format("%02d ",count);
            }
            System.out.println();
        }
    }
}