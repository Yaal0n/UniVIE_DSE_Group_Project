package cf;

public class CallbackImpl implements Callback<String>{
	private String data;
	private String targetInstanceID;
	private ErrorCode error;
	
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

	@Override
	public void setErrorCode(ErrorCode error) {
		this.error = error;
	}

	@Override
	public void onError() {
		System.out.println(this.error);
		System.out.println("Here muss man den Error behandeln");
	}

	
}
