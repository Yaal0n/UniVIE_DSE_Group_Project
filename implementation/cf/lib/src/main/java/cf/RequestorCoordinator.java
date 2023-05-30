package cf;

import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RequestorCoordinator implements Runnable{
	private HashMap<String, InstanceInfo> register = null;
	private String senderId = null;
	private ExecutorService executor = Executors.newFixedThreadPool(10); 
	
	private int portNumber;
	private String ipAdress;
	
	private boolean isClosed;
	
	private Queue<InvocationData> toDo;
	
	//Worker
	
	public RequestorCoordinator(HashMap<String, InstanceInfo> register,int port, String ip) {
		this.register = register;
		this.portNumber = port;
		this.ipAdress = ip;
		this.isClosed = false;
		this.toDo = new LinkedList<InvocationData>();
	}
	
	
	public synchronized void submitTask(InvocationData invocation) {
		toDo.add(invocation);
	}
	
	
	@Override
	public void run() {
		while(!isClosed()) {
			if(!this.toDo.isEmpty()) {
				InvocationData currentInvoc = toDo.poll();
				System.out.println("Coodrinator has polled an Invoc!");
				System.out.println(currentInvoc.getIpAdress());
				System.out.println(currentInvoc.getPort());
				System.out.println(currentInvoc.getParams());
			}
		}
		executor.shutdown();
		System.out.println("Requestor is stopped!");
	}
	
	private InstanceInfo performLookupInRegister(String targetID) {
		return null;
	}
	
	public synchronized void stop() {
		this.isClosed = true;
	}
	
	private synchronized boolean isClosed() {
		return this.isClosed;
	}
}
