import java.util.Scanner;
class p{
static Scanner sc=new Scanner(System.in);
public static void main(String args[]){
System.out.println("enter A number:");
int a=sc.nextInt();
System.out.println("enter B number:");
int b=sc.nextInt();
int i=a;
while(i<=b)
{
if(i%3==0)
{
System.out.println(i);
}
i++;
}
}
}