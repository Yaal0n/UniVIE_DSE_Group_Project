package cf;

import java.util.ArrayList;

public class MSForecast {
	//MS FORECAST
	public static void main(String[] args) {
		String instanceID = "MSForecast1";
		//FOR RECIEVING
		CommunicationFramework<?> cf = CommunicationFramework.getInstance();
		RecieverBroker<?> reciever = cf.createRecieverBroker(4010, "localhost",instanceID,InstanceType.MSForecast);
		IProcessRequest<Float, Float, String, String> remoteObject = new MSExchangeRemoteObject();
		reciever.registerRemoteObject(remoteObject);
		reciever.startListening();
		
	}

}
