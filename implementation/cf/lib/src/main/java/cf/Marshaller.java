package cf;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import messages.RequestMessage;
import messages.ResponseMessage;


public class Marshaller {
	
	public static byte[] marshallRequest(RequestMessage message) throws IOException {
		ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
        ObjectOutputStream objectStream = new ObjectOutputStream(byteStream);
        objectStream.writeObject(message);
        objectStream.flush();
        return byteStream.toByteArray();
	}
	
	public static RequestMessage unmarshallRequest(byte[] bytes) throws IOException, ClassNotFoundException {
		ByteArrayInputStream byteStream = new ByteArrayInputStream(bytes);
        ObjectInputStream objectStream = new ObjectInputStream(byteStream);
        RequestMessage message = (RequestMessage) objectStream.readObject();
        return message;
	}

	public static ResponseMessage<?> unmarshallResponse(byte[] bytes) throws IOException, ClassNotFoundException {
		ByteArrayInputStream byteStream = new ByteArrayInputStream(bytes);
        ObjectInputStream objectStream = new ObjectInputStream(byteStream);
        ResponseMessage<?> message = (ResponseMessage<?>) objectStream.readObject();
        return message;
	}
	
	public static byte[] marshallResponse(ResponseMessage<?> message) throws IOException {
		ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
        ObjectOutputStream objectStream = new ObjectOutputStream(byteStream);
        objectStream.writeObject(message);
        objectStream.flush();
        return byteStream.toByteArray();
	}
}

