import java.util.Scanner;
class main
{
	public static void main(String []args)
	{
		Scanner kb = new Scanner(System.in);
		System.out.println("Enter value :");
		int n =kb.nextInt();

		for(int i=n;i>=1;i--)
		{
			if(i%2==0)
			{
					for (int j=i;j<6;j++) 
				{
					System.out.print("  ");
				}
				for (int j=1;j<=i;j++) 
				{
					System.out.print(" "+j);
				}
				for (int j=i-1;j>=1;j--) 
				{
					System.out.print(" "+j);
				}
				System.out.println();
			}
			else
			{
					for (int j=i;j<6;j++) 
				{
					System.out.print("  ");
				}
				for (int j=i;j>=1;j--) 
				{
					System.out.print(" "+j);
				}
				for (int j=2;j<=i;j++) 
				{
					System.out.print(" "+j);
				}
				System.out.println();
			}

		}
	}
}