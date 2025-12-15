import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LanguageWriterTask implements Runnable {
	@Override
	public void run() {
		Tema1.languages.forEach((k, v) -> {
			if (v.isEmpty()) {
				return;
			}

			String fileName = k + ".txt";

			List<String> sortedValues = new ArrayList<>(v);
			Collections.sort(sortedValues);

			try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
				for (String s : sortedValues) {
					writer.write(s);
					writer.newLine();
				}
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		});
	}
}
