//a Program To Find Prime Numbers Between 1 to n NumbersJava//
import java.util.Scanner;
class Primenumsite
{
	public static void main(String arg[])	
	{
	int i,count;
    System.out.print("Enter n value : ");
	Scanner sc=new Scanner(System.in);
	long n=sc.nextLong();
    System.out.println("Prime numbers between 1 to "+n+" are ");           
	for(long j=2;j<=n;j++)
	    {
	        count=0;
	        for(i=1;i<=j;i++)
            {
              if(j%i==0)
             {
			  count++; 
			 }
            }
	if(count==2)
	 System.out.print(j+"  ");     
	    }
	
    }
}