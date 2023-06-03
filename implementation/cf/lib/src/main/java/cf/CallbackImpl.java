package cf;

public class CallbackImpl<T> implements Callback{
	private T data;

	@Override
	public void setResult(Object result) {
		this.data = (T) result;
	}

	@Override
	public void processResult() {
		System.out.println("CALLBACK: " + data);
	}
	
	
}
