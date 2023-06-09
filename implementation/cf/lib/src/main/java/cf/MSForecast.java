package cf;

import java.util.ArrayList;

public class MSForecast {
	//MS FORECAST
	public static void main(String[] args) {
		String instanceID = "MSForecast";
		//FOR RECIEVING
		CommunicationFramework<?> cf = CommunicationFramework.getInstance();
		RecieverBroker<?> reciever = cf.createRecieverBroker(4010, "localhost",InstanceType.MSForecast,instanceID);
		
		IProcessRequest<Float, Float, String, String> remoteObject = new MSForeCastRemoteObject();
		
		reciever.registerRemoteObject(remoteObject);
		reciever.startListening();
		//FOR SENDING
		
		SenderBroker sender = cf.createSenderBroker(instanceID, 3600, "localhost",InstanceType.MSForecast);
		sender.startRequestor();
		
		try {
			Thread.sleep(20000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		sender.stop();
		reciever.stopListening();
	}

}
