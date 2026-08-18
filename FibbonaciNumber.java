import java.util.Scanner;

class main
{
	public static void main(String []args)
	{
		Scanner kb= new Scanner(System.in);
		System.out.println("Enter the Number :");
		int n=kb.nextInt();

		int i=0,j=1,sum=0,m;
		for(m=3;m<=n;m++)
		{
			sum=i+j;
			i=j;
			j=sum;
		}

		if(n==1)
		{
			System.out.println("The "+n+" fibbonaci Number is : 0");
		}
		else if (n==2) 
		{
		  	System.out.println("The "+n+" fibbonaci Number is : 1");	
		}
		else
		{
			System.out.println("The "+n+" fibbonaci Number is : "+j);
		}
	}
}