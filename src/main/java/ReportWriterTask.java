import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

public class ReportWriterTask implements Runnable {
	@Override
	public void run() {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter("reports.txt"))) {
			writer.write("duplicates_found - " + Tema1.duplicateCount.get());
			writer.newLine();

			writer.write("unique_articles - " + Tema1.uniqueCount.get());
			writer.newLine();

			writer.write("best_author - " + Tema1.bestAuthor.getB() + " " + Tema1.bestAuthor.getA());
			writer.newLine();

			writer.write("top_language - " + Tema1.topLanguage.getB() + " " + Tema1.topLanguage.getA());
			writer.newLine();

			writer.write("top_category - "
					+ Tema1.topCategory.getB().replace(",", "").replaceAll("\\s+", "_")
					+ " " + Tema1.topCategory.getA());
			writer.newLine();

			writer.write("most_recent_article - " + Tema1.mostRecentArticle.getA() + " "
					+ Tema1.mostRecentArticle.getC());
			writer.newLine();

			writer.write("top_keyword_en - " + Tema1.topKeyword.getB() + " " + Tema1.topKeyword.getA());
			writer.newLine();
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}
}
