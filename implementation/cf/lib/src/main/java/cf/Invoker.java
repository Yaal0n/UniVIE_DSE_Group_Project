
package cf;

import java.net.DatagramPacket;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Invoker <T> extends Thread{
	private BlockingQueue<DatagramPacket> toDo;
	private T remoteObject;
	

	public Invoker(T remoteObject) {
		this.toDo = new ArrayBlockingQueue<DatagramPacket>(10);
		this.remoteObject = remoteObject;
	}
	
	
	public void addNewJob(DatagramPacket packet) {
		this.toDo.add(packet);
	}
	
	@Override
	public void run() {
		
		while(true) {
			try {
				DatagramPacket currentPacket = toDo.take();
				
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
	
	public byte[] invoke(byte[] data) {
		return null;
	}
	
}
