import java.util.*;
import java.io.*;
import java.net.*;
import java.util.*;
import java.io.*;
import java.net.*;

public class Server
{
    public static void main(String[] args) throws Exception
    {

        // Creating server socket at port 2000
        ServerSocket ss = new ServerSocket(2000);

        System.out.println("\nServer Started...");
        System.out.println("Waiting for Client...\n");

        // Accepting client connection
        Socket s = ss.accept();

        System.out.println("Client Connected Successfully!\n");



        // Input stream -> receive data from client
        BufferedReader br = new BufferedReader(
                new InputStreamReader(s.getInputStream()));



        // Output stream -> send data to client
        PrintStream ps = new PrintStream(
                s.getOutputStream());



        String msg;

        do
        {

            // Receiving message from client
            msg = br.readLine();

            System.out.println("Client Message : " + msg);



            // ================= REVERSING LOGIC =================
            // Converting string into StringBuilder
            // reverse() reverses the string
            // toString() converts back to String

            String rev = new StringBuilder(msg).reverse().toString();



            // Sending reversed string back to client
            ps.println(rev);

            System.out.println("Reversed Sent : " + rev + "\n");

        }
        while(!msg.equals("dne"));



        // Closing all streams and sockets
        System.out.println("Closing Connection...");

        br.close();
        ps.close();

        s.close();
        ss.close();
    }
}
public class Client 
{
	public static void main(String[] args) throws Exception
	{
		Socket clientsocket=new Socket("localhost",2000);
		System.out.println("\nClient Here");
		System.out.println("____________");
		
		//keyboard input
		BufferedReader input=new BufferedReader(new InputStreamReader(System.in));

		//input stream
		BufferedReader br=new BufferedReader(new InputStreamReader(clientsocket.getInputStream()));
		//output stream
		PrintStream ps=new PrintStream(clientsocket.getOutputStream());
		
		//Give inputs and recieve reversed outputs
		String msg;
		System.out.println();
		do
		{
			System.out.println("Provide Input:");
			msg=input.readLine();	//got input
			
			ps.println(msg);	//send input
			
			System.out.println("\nWaiting for Server Response...");
			
			msg=br.readLine();
			System.out.println("Reversed output:"+msg+"\n");
		}while(!msg.equals("dne"));
		
		System.out.println("\nClosing Client Socket");
		clientsocket.close();
		
		//closing streams
		input.close();
		br.close();
		ps.close();
	}
}
