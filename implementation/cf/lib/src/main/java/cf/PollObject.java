package cf;

public class PollObject <T>{
	private T result;
	private boolean isResultAvailable = false;
	
	public synchronized boolean isAvailable() {
		return isResultAvailable;
	}
	
	public synchronized T getResult() {
		return null;
	}
	public synchronized void setResult(T result) {
		
	}
}
