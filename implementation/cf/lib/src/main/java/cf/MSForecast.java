package cf;

import java.util.ArrayList;

public class MSForecast {
	//MS FORECAST
	public static void main(String[] args) {
		String instanceID = "MSForecast1";
		//FOR RECIEVING
		CommunicationFramework<?> cf = CommunicationFramework.getInstance();
		RecieverBroker<?> reciever = cf.createRecieverBroker(4010, "localhost",InstanceType.MSForecast,instanceID);
		IProcessRequest<Integer, String, Boolean, String> remoteObject = new MSForeCastRemoteObject();
		reciever.registerRemoteObject(remoteObject);
		reciever.startListening();
		//FOR SENDING
		SenderBroker sender = cf.createSenderBroker(instanceID, 3600, "localhost",InstanceType.MSForecast);
		sender.startRequestor();
		MSExchangeProxy proxy = sender.createExchangeProxy();
		
		
		CallbackImpl callback = new CallbackImpl("MSExchange1");
		
		 
		//remote Call
		for(int x = 0 ; x < 20; ++x) {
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
