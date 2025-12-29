import java.util.Scanner;
class A
{
	static Scanner sc=new Scanner(System.in);
	int a=sc.nextInt();
	A(int a,String s)
	{
		System.out.println(a+s);
		System.out.println(this.a);
	}
	void m1()
	{
		System.out.println("Hello");
	}
}
class B extends A
{
	int a=sc.nextInt();
	void m1(int a)
	{
		super.m1();
		System.out.println(super.a);
		System.out.println(a);
		System.out.println(this.a);
	}
	void m2()
	{
		this.m1(A.sc.nextInt());
		System.out.println("m2");
	}
	B(boolean b)
	{
		super(A.sc.nextInt(),sc.next());
		System.out.println("b");
	}
	B(float f)
	{
		this(A.sc.nextBoolean());
		System.out.println(f);
	}
	public static void main(String [] args)
	{
		B obj=new B(A.sc.nextFloat());
		obj.m2();	
	}
}