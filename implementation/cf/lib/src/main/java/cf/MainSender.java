package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class MainSender {

	public static void main(String[] args) throws IOException {
		DatagramSocket clientSocket = new DatagramSocket();

        // Konvertiere die Nachricht in ein Byte-Array
        String message = "Hallo, Server!";
        byte[] sendData = message.getBytes();

        // Erzeuge ein DatagramPacket für den Versand
        InetAddress IPAddress = InetAddress.getByName("localhost");
        DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length,IPAddress,1234);

        // Sende das DatagramPacket
        clientSocket.send(sendPacket);
        
        byte[] buffer = new byte[1000];
        DatagramPacket response = new DatagramPacket(buffer,buffer.length);
        clientSocket.receive(response);
        System.out.println("Sender has recieved response!");
	}

}
