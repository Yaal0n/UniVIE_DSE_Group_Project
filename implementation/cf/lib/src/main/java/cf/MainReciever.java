package cf;

import java.util.ArrayList;

public class MainReciever {
	//MS FORECAST
	public static void main(String[] args) {
		
		//FOR RECIEVING
		CommunicationFramework<?> cf = CommunicationFramework.getInstance();
		RecieverBroker<?> reciever = cf.createRecieverBroker(4010, "localhost",InstanceType.MSForecast);
		IProcessRequest<Integer, String, Boolean, String> remoteObject = new MSForeCastRemoteObject();
		reciever.registerRemoteObject(remoteObject);
		reciever.startListening();
		//FOR SENDING
		SenderBroker sender = cf.createSenderBroker("1234", 3600, "localhost",InstanceType.MSForecast);
		sender.startRequestor();
		MSExchangeProxy proxy = sender.createExchangeProxy();
		
		
		CallbackImpl<String> callback = new CallbackImpl<>();

		
		//remote Call
		for(int x = 0 ; x < 1; ++x) {
			proxy.asynch_callMSExchange(callback,x);
		}
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		sender.stop();
		reciever.stopListening();
	}

}
