package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class MainSender {

	public static void main(String[] args) throws IOException, ClassNotFoundException, InterruptedException {
		/*
		DatagramSocket clientSocket = new DatagramSocket();
		
		Runnable task = new Runnable() {

			@Override
			public void run() {
				 try {
				 ParameterObject<Integer,String,Boolean> params = new ParameterObject<Integer, String, Boolean>(1, "ping", true);

			     RequestMessage request = new RequestMessage(new InstanceInfo(InstanceType.MSExchange, 3000, "localhost", null),new InstanceInfo(InstanceType.MSExchange, 3000, "localhost", null), params);  
			     byte[] sendData = Marshaller.marshall(request);
			     InetAddress IPAddress = InetAddress.getByName("localhost");
			     DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length,IPAddress,1234);
			     clientSocket.send(sendPacket);
			     byte[] buffer = new byte[1000];
			     DatagramPacket recievePacket = new DatagramPacket(buffer,buffer.length);
			     clientSocket.receive(recievePacket);
			     ResponseMessage<?> response = (ResponseMessage<?>) Marshaller.unmarshall(recievePacket.getData());
			     System.out.println("Sender has recieved response!");
			     System.out.println((String)response.getResult());
				 }catch(IOException | ClassNotFoundException e) { 
				 }
			}
		};
		
		for(int x = 0; x < 15 ; ++x) {
			new Thread(task).start();
		}
		*/
		
		CommunicationFramework cf = CommunicationFramework.getInstance();
		SenderBroker senderBroker = cf.createSenderBroker("MSA", 3500, "localhost");
		senderBroker.startRequestor();
		
		MSForeCastProxy proxy = senderBroker.createForeCastProxy();
		
		
		for(int x = 0 ; x < 10; ++x) { 
			proxy.asynch_getCounter(x, "ping", false);
		}
	

		
		Thread.sleep(10000);
		senderBroker.stop();
		
	}
}
