package cf;

import java.util.Map;
import java.util.UUID;

public class UUIDGenerator {
	public static String generateUUID(Map<String,ResponseMessage>responseMap) {
		UUID uuid = UUID.randomUUID();
		boolean keyAlreadyUsed = false;
		synchronized(responseMap) {
			if(responseMap.containsKey(uuid))
				keyAlreadyUsed = true;
		}
		if(keyAlreadyUsed) 
			uuid = UUID.randomUUID();
        return uuid.toString();
	}
}
