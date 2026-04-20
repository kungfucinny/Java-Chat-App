package TimeServer;

import java.net.*;
import java.util.*;
import java.text.SimpleDateFormat;

public class server {
	public static void main(String[] args) {		
		System.out.println("Creator: Tyler Cinnamon");
		System.out.println("Time Server based on UDP");
		System.out.println("-------------------------------------");
		
		//asking user for port number
		Scanner scan = new Scanner(System.in);
		int port = 0;
		try {
			System.out.println("Enter the time server port number: ");
			port = Integer.parseInt(scan.nextLine());
		} catch(Exception ex) {
			System.out.println("You must input a valid port number");
			System.exit(1);		
		}
		scan.close();
	
	//implement datagram socket
		DatagramSocket dsock = null;
		try {
			System.out.println("Waiting for client connection...");
			dsock = new DatagramSocket(port);
			while(true) {
				byte[] buffer = new byte[1024];
				DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);
				dsock.receive(receivePacket);
				String id = new String(receivePacket.getData(), 0, receivePacket.getLength());
				System.out.print("Message from: [" + id + "]");
			
				//send current time to connected client
				SimpleDateFormat sformat = new SimpleDateFormat("MM-dd-yyyy hh:mm:ss a");
				String sdate = sformat.format(new Date());
				System.out.println("[Send current time: " + sdate + " to Client: " + receivePacket.getAddress().getHostAddress() +"]");
				DatagramPacket sendPacket = new DatagramPacket(sdate.getBytes(), sdate.getBytes().length, receivePacket.getAddress(), receivePacket.getPort());
				dsock.send(sendPacket);
			}
		}catch(Exception ex) {
			System.out.println(ex);
		}finally {
			if(dsock != null)
				dsock.close();
		}
	}
}
