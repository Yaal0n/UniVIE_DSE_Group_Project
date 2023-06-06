package cf;

public class CallbackImpl implements Callback<String>{
	private String data;
	
	@Override
	public void setResult(String result) {
		this.data = result;
	}

	@Override
	public void processResult() {
		System.out.println("CALLBACK: " + data);
	}
}
