import java.util.*;
import java.io.*;
class Server
{
public static void main(String[]args) trows Exception
{
ServerSocket ss=new ServerSocket(8888);
Socket s=ss.accept();
DataInputStream dis = new DataInputStream(s.getInputStream());
System.out.println(dis.readUTF());
dis.close();
}
} 
