public class AuthorTask extends NewsTask {
	public AuthorTask(Article article) {
		super(article);
	}

	@Override
	public void run() {
		if (Tema1.removed.containsKey(article.getUuid())) {
			return;
		}

		Tema1.authors.compute(article.getAuthor(), (k, v) -> {
			if (v == null) {
				return 1;
			}
			return v + 1;
		});

		Tema1.setBestAuthor(new Pair<>(Tema1.authors.get(article.getAuthor()), article.getAuthor()));
	}
}
