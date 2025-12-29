import java.util.*;
class J
{
static Scanner sc=new Scanner(System.in);
static int a=sc.nextInt();
boolean b=sc.nextBoolean();
void m1()
{
System.out.println("Kumar");
}
J(int a)
{
System.out.print("con");
}
}
class B extends J
{
static float b =sc.nextFloat();
String s = sc.next();
B()
{
super(sc.nextInt());
}
B(int a)
{
this();
}
void m2()
{
System.out.println("palkonda");
}
}
class main
{
public static void main(String[] args)
{
B obj=new B(12);
obj.m1();
}
}

