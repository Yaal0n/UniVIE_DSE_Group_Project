package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.UUID;

public class MSProsumerMain {
	
	public static void main(String[] args) throws IOException, ClassNotFoundException, InterruptedException {
		CommunicationFramework<?> cf = CommunicationFramework.getInstance();
		String instanceID = "MSProsumer1";
		
		//FOR SENDING
		SenderBroker senderBroker = cf.createSenderBroker(3502, "localhost",instanceID,InstanceType.MSProsumer);
		senderBroker.startRequestor();
		
		//FOR RECIEVING
		RecieverBroker<?> recieverBroker = cf.createRecieverBroker(6000, "localhost",instanceID,InstanceType.MSProsumer);
		IProcessRequest<Float, Float, String, String> remoteObject = new MSExchangeRemoteObject();
		recieverBroker.registerRemoteObject(remoteObject);
		recieverBroker.startListening();
		
		
		
		
		
		//USE CASE OFFER BITS AND ASK TO ANY KNOWN MSEXCHANGE
		
		MSProsumerMain.offerBitsAndAsks(senderBroker);
		
		//USE CASE ASK FORECAST FOR FORECAST
		
		//MSProsumerMain.askForForecast(senderBroker);
		
		System.out.println("ASYNCH TEST");
		Thread.sleep(10000);
		
		
		senderBroker.stop();
	}
	
	static void askForForecast(SenderBroker senderBroker) throws InterruptedException {
		ParameterObject<ProsumerOffer,Float,String> params = new ParameterObject<ProsumerOffer,Float,String>
		(new ProsumerOffer
				(null, 0, 0),3.15f,"");
		RequestMessage request = new RequestMessage(params,InstanceType.MSForecast);
		MSForecastMethods methodName = MSForecastMethods.calculateForeCast;
		request.setMethodName(methodName);
		
		/*
		while(!senderBroker.checkIfInstanceTypeIsOnline(InstanceType.MSForecast)) {
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		*/
	
		Callback callback = new CallbackImpl();
		senderBroker.send(request,callback);
	}
	
	static void offerBitsAndAsks(SenderBroker senderBroker) {
		ParameterObject<Float,Float,String> params = new ParameterObject<Float,Float,String>(3.14f,3.15f,"");
		RequestMessage request = new RequestMessage(params,InstanceType.MSExchange);
		MSExchangeMethods methodName = MSExchangeMethods.BitsAndAsk;
		
		request.setMethodName(methodName);
		
		
		while(!senderBroker.checkIfInstanceTypeIsOnline(InstanceType.MSExchange)) {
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
