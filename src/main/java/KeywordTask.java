import java.util.Scanner;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class KeywordTask extends NewsTask {
	private final int start;
	private int end;

	public int getStart() {
		return start;
	}

	public int getEnd() {
		return end;
	}

	public KeywordTask(Article article, int start, int end) {
		super(article);

		this.start = Integer.max(Integer.min(start, end), 0);
		this.end = Integer.min(Integer.max(start, end), article.getText().length());

		while (this.end < article.getText().length() && article.getText().charAt(this.end) != ' ') {
			this.end++;
		}
	}

	@Override
	public void run() {
		if (Tema1.removed.containsKey(article.getUuid())) {
			return;
		}

		Scanner sc = new Scanner(article.getText().substring(start, end));
		sc.useDelimiter("\\s+");
		while (sc.hasNext()) {

			String word = sc.next().toLowerCase().replaceAll("[^a-z]+", "");

			if (Tema1.linkingWords.contains(word) || word.isEmpty()) {
				continue;
			}

			Set<String> set
					= Tema1.keywordsInArticles.computeIfAbsent(word, k -> ConcurrentHashMap.newKeySet());
			if (set.add(article.getUuid())) {
				Tema1.setTopKeyword(new Pair<>(set.size(), word));
			}
		}
	}
}
