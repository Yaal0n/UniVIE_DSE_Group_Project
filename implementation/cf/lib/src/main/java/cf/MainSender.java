package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;

public class MainSender {
	//MSEXCHANGE
	
	
	public static void main(String[] args) throws IOException, ClassNotFoundException, InterruptedException {
		CommunicationFramework<?> cf = CommunicationFramework.getInstance();
		//FOR SENDING
		SenderBroker senderBroker = cf.createSenderBroker("MSA", 3500, "localhost",InstanceType.MSExchange);
		senderBroker.startRequestor();
		MSForeCastProxy proxy = senderBroker.createForeCastProxy();
		
		//FOR RECIEVING
		RecieverBroker<?> recieverBroker = cf.createRecieverBroker(5050, "localhost", InstanceType.MSExchange);
		IProcessRequest<Integer, String, Boolean, String> remoteObject = new MSExchangeRemoteObject();
		recieverBroker.registerRemoteObject(remoteObject);
		recieverBroker.startListening();
		
		
		CallbackImpl<String> callback = new CallbackImpl<>();
		
		
		//remoteCall
		for(int x = 0; x < 1; ++x) {
			proxy.asynch_getCounter(callback,x, "ping", false);
		}
		
		Thread.sleep(10000);
		//SHUTDOWN EVERYTHING
		senderBroker.stop();
		recieverBroker.stopListening();
	}
}
