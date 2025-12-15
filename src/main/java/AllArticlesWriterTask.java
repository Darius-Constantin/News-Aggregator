import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AllArticlesWriterTask implements Runnable {
	@Override
	public void run() {
		List<Pair<String, String>> sortedArticles = new ArrayList<>(Tema1.articles);
		sortedArticles.sort(new PublishedComparator());

		try (BufferedWriter writer = new BufferedWriter(new FileWriter("all_articles.txt"))) {
			for (Pair<String, String> article : sortedArticles) {
				writer.write(article.getA() + " " + article.getB());
				writer.newLine();
			}
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}
}
