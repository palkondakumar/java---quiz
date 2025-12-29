import java.util.*;
import java.io.*;
class Server
{
public static void main(String[]args) trows Exception
{
Socket s=new Socket("lcalhost",8888);

DataOutputStream dos = new DataOutPutStream(s.getInputStream());
dos.writeUTF("i am client");
dos.close();

}
} 
