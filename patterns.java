class main 
{
	public static void main(String [] args)
	{
		for(int i=0;i<11;i++)
		{
			if (i==0 || i==10) 
			{
				for (int j=0;j<11 ;j++ ) 
				{
					System.out.print("* ");
				}
				System.out.println( );
			}

			if(0<i && i<5)
			{
				System.out.print("* ");
				for(int j=1;j<5;j++)
				{
					if (j==(5-i))
					{
						System.out.print("* ");
					}
					else
					{
						System.out.print("  ");
					}
				}

				System.out.print("  ");

				for(int j=6;j<10;j++)
				{
					if (j==(5+i))
					{
						System.out.print("* ");
					}
					else
					{
						System.out.print("  ");
					}
				}

				System.out.print("* ");
				System.out.println("  ");

			}

			if (i==5) 
			{
				System.out.print("* ");

				for(int j=1;j<10;j++)
				{
					System.out.print("  ");
				}
				System.out.print("* ");
				System.out.println(" ");
			}

			if(5<i && i<10)
			{
				System.out.print("* ");
				for(int j=1;j<5;j++)
				{
					if (j==(i-5))
					{
						System.out.print("* ");
					}
					else
					{
						System.out.print("  ");
					}
				}

				System.out.print("  ");

				for(int j=6;j<10;j++)
				{
					if (j==(15-i))
					{
						System.out.print("* ");
					}
					else
					{
						System.out.print("  ");
					}
				}

				System.out.print("* ");
				System.out.println("  ");

			}
		}
	}
}