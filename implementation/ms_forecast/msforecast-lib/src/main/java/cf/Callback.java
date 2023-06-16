package cf;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

public interface Callback {
	public void setResponses(HashMap<String,ResponseMessage> responses);
	public void onSuccess();
	public void onError();
}
