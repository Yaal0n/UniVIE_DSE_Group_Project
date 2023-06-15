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
		String instanceID = "Exchange2";
		
		//FOR RECIEVING 
		RecieverBroker<?> recieverBroker = cf.createRecieverBroker(5049, "localhost",instanceID,InstanceType.MSExchange);
		IProcessRequest<Float, Float, String, String> remoteObject = new MSExchangeRemoteObject();
		recieverBroker.registerRemoteObject(remoteObject);
		recieverBroker.startListening();
		
		//FOR SENDING
		SenderBroker senderBroker = cf.createSenderBroker(8001, "localhost",instanceID,InstanceType.MSExchange);
		senderBroker.startRequestor();
		
		
		for(int x = 0 ; x < 3 ; ++x) {
		MSExchange2.askProsumer(senderBroker);
		}
		
	}
	
	static void askProsumer(SenderBroker senderBroker) throws InterruptedException {
		ParameterObject<ProsumerOffer,Float,String> params = new ParameterObject<ProsumerOffer,Float,String>
		(new ProsumerOffer
				("MSEXHANGE2", 0, 0),3.15f,"");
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
