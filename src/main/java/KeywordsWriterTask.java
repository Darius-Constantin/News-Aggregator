import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class KeywordsWriterTask implements Runnable {
	@Override
	public void run() {
		List<Pair<String, Integer>> list = new ArrayList<>(Tema1.keywordsInArticles.size());

		for (var e : Tema1.keywordsInArticles.entrySet()) {
			list.add(new Pair<>(e.getKey(), e.getValue().size()));
		}

		list.sort(new KeywordComparator());

		try (BufferedWriter writer = new BufferedWriter(new FileWriter("keywords_count.txt"))) {
			for (var p : list) {
				writer.write(p.getA() + " " + p.getB());
				writer.newLine();
			}
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}
}
