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
		String instanceID = "MSExchange2";
		//FOR SENDING
		SenderBroker senderBroker = cf.createSenderBroker(instanceID, 3501, "localhost",InstanceType.MSExchange);
		senderBroker.startRequestor();
		MSForeCastProxy forecastProxy = senderBroker.createForeCastProxy();
		MSExchangeProxy exchangeProxy = senderBroker.createExchangeProxy(); 
		
		//FOR RECIEVING 
		RecieverBroker<?> recieverBroker = cf.createRecieverBroker(5000, "localhost", InstanceType.MSExchange,instanceID);
		IProcessRequest<Float, Float, String, String> remoteObject = new MSExchangeRemoteObject();
		recieverBroker.registerRemoteObject(remoteObject);
		recieverBroker.startListening();
		
		Thread.sleep(20000);
		//SHUTDOWN EVERYTHING
		senderBroker.stop();
		recieverBroker.stopListening();
	}
}
