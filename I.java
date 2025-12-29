import java.util.*;
interface A
{
 		int  m1(int a);
 		boolean m2(double b);
		}
 class B implements A
{
		static Scanner sc=new Scanner(System.in);
		public int m1(int a)
		{
			System.out.print(a);
			return sc.nextInt();
		}
		public boolean m2(double b)
		{
			System.out.print(b);
			return sc.nextBoolean();
		}
		public static void main(String[]args)
		{
			B obj=new B();
			System.out.print(obj.m1(sc.nextInt()));
			System.out.print(obj.m2(sc.nextDouble()));
		}
	}


