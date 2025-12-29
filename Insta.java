class Insta
{
	private String Uname="Abhi";
	private int password=1234;
	private int mobilenum=8179;
	Insta(String Uname,int password,int mobilenum)
	{
		this.Uname=Uname;
		this.password=password;
		this.mobilenum=mobilenum;
	}

}
class User 
{
	public static void main(String[] args)
	{
		Insta obj=new Insta("Abhilash",4567,7989);
		System.out.print(obj.Uname);
		
	}
}