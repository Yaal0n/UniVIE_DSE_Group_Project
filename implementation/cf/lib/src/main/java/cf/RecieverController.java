package cf;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RecieverController <T> implements Runnable {
	private int port;
	private String ipAdress;
	private DatagramSocket socket;
	
	private ExecutorService executor = Executors.newFixedThreadPool(10); 
	private BlockingQueue<DatagramPacket> toSend = new ArrayBlockingQueue<>(10);  
	
	private boolean isClosed = false;
	
	private Invoker invoker;
	private RecieverRequestHandler<T> handler;
	private BlockingQueue<DatagramPacket> outGoing;
	private IProcessRequest<?,?,?,?> remoteObject;
	public RecieverController(int port, String ipAdress,IProcessRequest<?,?,?,?> remoteObject) {
		this.port = port;
		this.ipAdress = ipAdress;
		this.outGoing = new ArrayBlockingQueue<>(10);
		this.remoteObject = remoteObject;
	}
	
	
	@Override
	public void run() {
		try {
			socket = new DatagramSocket(port,InetAddress.getByName(ipAdress));
			while(!this.isClosed()) {
				byte[] buffer = new byte[1000];
				DatagramPacket packet = new DatagramPacket(buffer,buffer.length);
				System.out.println("Server is waiting...");
				socket.receive(packet);
				System.out.println("Server has recieved Packet...");
				executor.execute(new RecieverRequestHandler<T>(packet,remoteObject,socket));
			}
			executor.shutdown();
		}catch(IOException e) {
			if(isClosed) {
				System.out.println("Server is closed...");
				executor.shutdown();
			}
			e.getStackTrace();
		}
	}
	
	public synchronized void stop() {
		this.isClosed = true;
		this.socket.close();
	}
	
	private synchronized boolean isClosed() {
		return this.isClosed;
	}
	
}
