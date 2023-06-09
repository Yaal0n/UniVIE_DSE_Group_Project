package cf;

public interface Callback <T>{
	public void setResult(T result);
	public void processResult();
	public String getTargetInstanceID();
	public void setErrorCode(ErrorCode error);
	public void onError(); //für error Handling!
}
