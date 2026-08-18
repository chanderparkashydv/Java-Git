import java.util.Scanner;

class main
{
	public static void main(String []args)
	{
		Scanner kb= new Scanner(System.in);
		System.out.println("Enter the Number :");
		int n=kb.nextInt();

		int t=n,count=0,p=1,r;

		while(t>0)
		{
			count++;
			t/=10;
		}
		for(int i=count;i>=1;i--)
		{
			for(int j=i-1;j>0;j--)
			{
				p=p*10;
			}
			r=n/p;
			System.out.println(r%10);
			p=1;

		}
	}
}