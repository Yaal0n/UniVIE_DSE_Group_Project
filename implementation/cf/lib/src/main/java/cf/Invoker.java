
package cf;

import java.io.IOException;


public class Invoker <T>{
	private IProcessRequest<?, ?, ?, ?> remoteObject;
	

	public Invoker(IProcessRequest<?, ?, ?, ?> remoteObject) {
		this.remoteObject = remoteObject;
	}
	
	
	public byte[] invoke(byte[] data) {
		ResponseMessage<T> response = new ResponseMessage<T>(null,null);
		
		try {
			RequestMessage request = (RequestMessage) Marshaller.unmarshallReqeust(data);
			ParameterObject params = request.getParameterObject();
			System.out.println("Invoker: " + params);
			
			T result = (T) remoteObject.process(params);
			
			response.setResult(result);
			response.setErrorCode(ErrorCode.OK);
			byte[] test = Marshaller.marshallResponse(response);
			ResponseMessage<?> testResponse = Marshaller.unmarshallResponse(test);
			System.out.println(testResponse.getErrorCode());
			System.out.println(testResponse.getResult());

			return Marshaller.marshallResponse(response);
			
		} catch (ClassNotFoundException | IOException e) {
			response.setErrorCode(ErrorCode.ERROR);
			e.printStackTrace();
		}
		return null;
	}	
}
