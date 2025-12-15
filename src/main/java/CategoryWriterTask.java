import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CategoryWriterTask implements Runnable {
	@Override
	public void run() {
		for (var entry : Tema1.categories.entrySet()) {
			var category = entry.getKey();
			var articles = entry.getValue();

			if (articles.isEmpty())
				continue;

			String fileName = category.replace(",", "")
					.replaceAll("\\s+", "_") + ".txt";

			List<String> sorted = new ArrayList<>(articles);
			Collections.sort(sorted);

			try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
				for (String article : sorted) {
					writer.write(article);
					writer.newLine();
				}
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}
	}
}
