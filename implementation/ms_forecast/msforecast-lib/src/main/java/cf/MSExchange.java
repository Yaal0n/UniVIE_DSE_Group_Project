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
		
		//FOR RECIEVING 
		RecieverBroker<?> recieverBroker = cf.createRecieverBroker(5050, "localhost",instanceID,InstanceType.MSExchange);
		IProcessRequest<Float, Float, String, String> remoteObject = new MSExchangeRemoteObject();
		recieverBroker.registerRemoteObject(remoteObject);
		recieverBroker.startListening();
		
		/*
		//FOR SENDING
		SenderBroker senderBroker = cf.createSenderBroker(8000, "localhost",instanceID,InstanceType.MSExchange);
		senderBroker.startRequestor();
		*/
		
		
		
		
		//for(int x  = 0 ; x < 3; ++x) {
		//	MSExchange.askProsumer(senderBroker);
		//}
		Thread.sleep(20000);
		//SHUTDOWN EVERYTHING
		//recieverBroker.stopListening();
	}
	
	static void askProsumer(SenderBroker senderBroker) throws InterruptedException {
		ParameterObject<ProsumerOffer,Float,String> params = new ParameterObject<ProsumerOffer,Float,String>
		(new ProsumerOffer
				("MSEXHANGE1", 0, 0),3.15f,"");
		RequestMessage request = new RequestMessage(params,InstanceType.MSProsumer);
		MSProsumerMethods methodName = MSProsumerMethods.receiveTransaction;
		request.setMethodName(methodName);
		
		
		while(!senderBroker.checkIfInstanceTypeIsOnline(InstanceType.MSProsumer)) {
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		Callback callback = new CallbackImpl();
		senderBroker.send(request,callback);
	}
	
	
}
