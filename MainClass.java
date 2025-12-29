class Parent 
{
 public Parent()   
{
    System.out.println("parent class constructor called");
}
}
class Child extends Parent
{
   public Child()
   {
        super();
      System.out.println("child class constructor called");  
    }
}
public class MainClass 
    {
      public static void main(String[]args)  
    {
        System.out.println("Main method with String[]args called");
    Child child=new Child();
    }
      public static void main(int[]args)  
    {
        System.out.println("Main method with int[]args called");
    }
          public static void main(double[]args)  
    {
        System.out.println("Main method with double[]args called");
    }
          public static void main(String args)  
    {
        System.out.println("Main method with String[]args called");
    }
    }