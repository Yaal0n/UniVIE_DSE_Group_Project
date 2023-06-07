package cf;

public class CallbackImpl implements Callback<String>{
	private String data;
	private String targetInstanceID;
	
	public CallbackImpl(String id) {
		this.targetInstanceID = id;
	}
	
	@Override
	public void setResult(String result) {
		this.data = result;
	}

	@Override
	public void processResult() {
		System.out.println("CALLBACK: " + data);
	}

	@Override
	public String getTargetInstanceID() {
		return this.targetInstanceID;
	}
}
