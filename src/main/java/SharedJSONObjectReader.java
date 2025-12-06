import java.io.FileInputStream;
import java.io.IOException;

public class SharedFileReader {
	private FileInputStream fis;

	public SharedFileReader(String filePath) throws IOException {
		this.fis = new FileInputStream(filePath);
	}

	public String readChunk(int size)
}
