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
		String instanceID = "MSProsumer";
		
		//FOR SENDING
		SenderBroker senderBroker = cf.createSenderBroker(instanceID, 3502, "localhost",InstanceType.MSExchange);
		senderBroker.startRequestor();
		MSForeCastProxy forecastProxy = senderBroker.createForeCastProxy();
		MSExchangeProxy exchangeProxy = senderBroker.createExchangeProxy(); 
		
		//FOR RECIEVING 
		RecieverBroker<?> recieverBroker = cf.createRecieverBroker(6000, "localhost", InstanceType.MSExchange,instanceID);
		IProcessRequest<Float, Float, String, String> remoteObject = new MSExchangeRemoteObject();
		recieverBroker.registerRemoteObject(remoteObject);
		recieverBroker.startListening();
		
		
		CallbackImpl callbackForForecast = new CallbackImpl("MSForecast");
		CallbackImpl callbackForExchange = new CallbackImpl("MSExchange");

		
		Thread.sleep(2000);
		
		//remoteCall to ForeCast
		//boolean ob gebroadcastet werden soll oder nicht!
		//wenn nicht broadcast dann muss die ID der Instanz angegeben werden im callback.
		//in diesem fall "MSForecast"
		
		
		forecastProxy.getForecast(callbackForForecast, false);
		
		ParameterObject<Float,Float,String> params = new ParameterObject<Float,Float,String>(3.14f,3.15f,"offer/bits");

		//remoteCall to Exchange mit Broadcasting;
		
		exchangeProxy.sendOfferToExchange(callbackForExchange, params, true);
		
		//mann bekommt keinen Response zurück. Man muss aber checken ob ein errorCode im Callback drinnen ist. weil es sein könnte das nicht alle erreicht wurden.
		//ihr müsst euch eine ID schicken für die in dem Call da sonst duplikaten auftreten können.
		
		
		Thread.sleep(20000);
		//SHUTDOWN EVERYTHING
		senderBroker.stop();
		recieverBroker.stopListening();
	}
}
