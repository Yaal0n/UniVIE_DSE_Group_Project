package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;

public class MSExchange2 {
	//MSEXCHANGE
	
	public static void main(String[] args) throws IOException, ClassNotFoundException, InterruptedException {
		
		CommunicationFramework<?> cf = CommunicationFramework.getInstance();
		
		//FOR RECIEVING 
		RecieverBroker<?> recieverBroker = cf.createRecieverBroker(5049, "localhost","Exchange2",InstanceType.MSExchange);
		IProcessRequest<Float, Float, String, String> remoteObject = new MSExchangeRemoteObject();
		recieverBroker.registerRemoteObject(remoteObject);
		recieverBroker.startListening();
		
		Thread.sleep(20000);
		//SHUTDOWN EVERYTHING
		//recieverBroker.stopListening();
	}
	
}
