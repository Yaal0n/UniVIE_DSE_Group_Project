package cf;

public class Main {

	public static void main(String[] args) {
		CommunicationFramework cf = CommunicationFramework.getInstance();
		RecieverBroker reciever = cf.createRecieverBroker(1234, "localhost");
		
		reciever.startListening();
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		reciever.stopListening();
		
	}

}
