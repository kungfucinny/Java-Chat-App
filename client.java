package TimeServer;

import java.net.*;
import java.util.Scanner;
import java.io.*;
public class client{
	public static void main(String[] args)
		System.out.println("Creator: Tyler Cinnamon");
		System.out.println("Time Client based on UDP");
		System.out.println("-------------------------------------");
		
		Scanner scan = new Scanner(System.in);
		
		//User input valid IP address
		InetAddress inetaddr = null;
		try {
			System.out.println("Enter the time server IP: ");
			inetaddr = InetAddress.getByName(scan.nextLine());
		} catch(UnknownHostException e) {
			System.out.println("Enter a valid IP address");
			System.exit(1);
		}
		
		//User input valid port number
		int port = 0;
		try {
			System.out.println("Enter the time server port number: ");
			port = Integer.parseInt(scan.nextLine());
		}catch(Exception ex) {
			System.out.println("You must input a valid port number");
			System.exit(1);
		}
		
		//User input user ID
		System.out.println("Enter user ID: ");
		String id = scan.nextLine();
		
		//Datagram Socket
		DatagramSocket dsock = null;
		try {
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			dsock = new DatagramSocket();
			String line = null;
			while((line = br.readLine()) != null) {
				if(line.equals("quit") || line.equals("exit")) {
					break;
				}
			
				//Transmissions
				//Send id/IP info to server
				line = id + ":" + line;
				DatagramPacket sendPacket = new DatagramPacket(line.getBytes(), line.getBytes().length, inetaddr, port);
				dsock.send(sendPacket);
			
				//receive
				byte[] buffer = new byte[200];
				DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);
				dsock.receive(receivePacket);
				//Time output
				String msg = new String(receivePacket.getData(), 0, receivePacket.getData().length);
				System.out.println("Recieved time from server: " + msg.trim());
			}
			System.out.println("Client Logout...");
			
		}catch(Exception ex) {
			System.out.println(ex);
		}finally {
			if(dsock != null)
				dsock.close();
			
		}
	}
}