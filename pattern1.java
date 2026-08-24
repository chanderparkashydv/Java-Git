import java.util.Scanner;
class main
{
	public static void main(String []args)
	{
		Scanner kb = new Scanner(System.in);
		System.out.println("Enter value :");
		int n =kb.nextInt();

		for(int i=1;i<=n;i++)
		{
			for (int j=n;j>i;j--) 
			{
				System.out.print("  ");
			}
			for (int j=1;j<=i;j++) 
			{
				System.out.print(" "+j);
			}
			System.out.println();

		}
	}
}