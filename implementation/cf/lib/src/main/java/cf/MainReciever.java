package cf;

public class MainReciever {

	public static void main(String[] args) {
		
		
		CommunicationFramework<?> cf = CommunicationFramework.getInstance();
		RecieverBroker<?> reciever = cf.createRecieverBroker(4010, "localhost",InstanceType.MSForecast);
		
		IProcessRequest<Integer, String, Boolean, String> remoteObject = new RemoteObject();
		reciever.registerRemoteObject(remoteObject);
		reciever.startListening();
		
		
		//ParameterObject<Integer, String, Boolean> parameterObject = new ParameterObject<>(1,"Hello World!",null);
		
		//String res = remoteObject.process(parameterObject);
		//System.out.println(res);
		
		
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		//reciever.stopListening();
		
	}

}
