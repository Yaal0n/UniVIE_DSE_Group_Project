package cf;

import java.util.HashMap;

public interface Callback {
	public void setResponses(HashMap<String,ResponseMessage<?>> responses);
	public void onSuccess();
	public void onError();
}



