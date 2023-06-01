package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class MainSender {

	public static void main(String[] args) throws IOException, ClassNotFoundException, InterruptedException {
		CommunicationFramework cf = CommunicationFramework.getInstance();
		SenderBroker senderBroker = cf.createSenderBroker("MSA", 3500, "localhost");
		//RecieverBroker recieverBroker = cf.createRecieverBroker(3000, "localhost");
		//sending on 3500
		//recieving Server on 3000
		
		senderBroker.startRequestor();
		//recieverBroker.startListening();
		
		MSForeCastProxy proxy = senderBroker.createForeCastProxy();
		
		for(int x = 0 ; x < 100; ++x) { 
			proxy.asynch_getCounter(x, "ping", false);
		}
		Thread.sleep(10000);
		senderBroker.stop();
	}
}
