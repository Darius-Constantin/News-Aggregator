import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class SharedJSONObjectReader<T> {
	private final JsonParser parser;
	private final Class<T> type;

	public SharedJSONObjectReader(String filePath, Class<T> type) throws IOException {
		this.type = type;
		JsonFactory factory = new JsonFactory();
		this.parser = factory.createParser(new File(filePath));
		JsonToken token = parser.nextToken();
		if (token != JsonToken.START_ARRAY) {
			throw new IOException("Expected START_ARRAY but got " + token);
		}
	}

	public T readNextObject(ObjectMapper mapper) throws IOException {
//		synchronized (parser) {
			JsonToken token = parser.nextToken();
			if (token == JsonToken.END_ARRAY || token == null) {
				return null;
			}

			return mapper.readValue(parser, type);
//		}
	}
}
