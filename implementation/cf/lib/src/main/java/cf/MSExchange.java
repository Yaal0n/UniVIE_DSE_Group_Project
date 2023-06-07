package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;

public class MSExchange {
	//MSEXCHANGE
	
	public static void main(String[] args) throws IOException, ClassNotFoundException, InterruptedException {
		CommunicationFramework<?> cf = CommunicationFramework.getInstance();
		String instanceID = "MSExchange1";
		//FOR SENDING
		SenderBroker senderBroker = cf.createSenderBroker(instanceID, 3500, "localhost",InstanceType.MSExchange);
		senderBroker.startRequestor();
		MSForeCastProxy proxy = senderBroker.createForeCastProxy();
		
		//FOR RECIEVING 
		RecieverBroker<?> recieverBroker = cf.createRecieverBroker(5050, "localhost", InstanceType.MSExchange,instanceID);
		IProcessRequest<Integer, String, Boolean, String> remoteObject = new MSExchangeRemoteObject();
		recieverBroker.registerRemoteObject(remoteObject);
		recieverBroker.startListening();
		
		CallbackImpl callback = new CallbackImpl("MSForecast1");
		
		
		//remoteCall
		for(int x = 0; x < 10; ++x) {
			proxy.asynch_getCounter(callback,x, "ping", false);
		}
		System.out.println("TEST ASYNCH!!!!");
		
		Thread.sleep(10000);
		//SHUTDOWN EVERYTHING
		senderBroker.stop();
		recieverBroker.stopListening();
	}
}
