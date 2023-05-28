
package cf;

import java.net.DatagramPacket;
import java.util.concurrent.BlockingQueue;

public class Invoker extends Thread{
	private BlockingQueue<DatagramPacket> toDo;
	private IProcessRequest<?, ?, ?, ?> remoteObject;
	

	public Invoker(IProcessRequest<?, ?, ?, ?> remoteObject) {
		this.remoteObject = remoteObject;
	}
	
	
	public byte[] invoke(byte[] data) {
		System.out.println("Invocation...");
		remoteObject.process(null);
		return new byte[1000];
	}	
	
}
