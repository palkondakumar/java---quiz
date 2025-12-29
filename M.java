import java.util.*;
class M{
M(){
System.out.print("default");
}
M(String st){
System.out.print(st);
}
M(int a, int b)
{
System.out.println(a+" "+b);
}
M(String s, float f, double d)
{
System.out.println(s+" "+f+" " +d);
}
public static void main(String[]args){
Scanner sc=new Scanner(System.in);
M obj = new M();
new M(sc.next());
new M(sc.nextInt(),sc.nextInt());
new M(sc.next(),sc.nextFloat(),sc.nextDouble());
}
}