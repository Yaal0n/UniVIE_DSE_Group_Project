package CF;

public class PollObject <T>{
	private T result;
	private boolean isResultAvailable = false;
	
	public synchronized boolean isResultAvailable() {
		return this.isResultAvailable;
	}
	
	public synchronized T getResult() {
		return this.result;
	}
	public synchronized void setResult(T result) {
		this.result = result;
		isResultAvailable = true;
	}
}
