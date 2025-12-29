class A 
{
    private int mobileno;

public int getMobileno() 
{
    return mobileno;
}
public void setMobileno(int mobileno)
{
    this.mobileno=mobileno;
}
}
class Test
{
    public static void main(String[]args)
{
    A obj=new A();
    obj.setMobileno(90065);
    System.out.println(obj.getMobileno());
}
}