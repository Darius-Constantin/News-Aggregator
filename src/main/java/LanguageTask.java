public class LanguageTask extends NewsTask {
	public LanguageTask(Article article) {
		super(article);
	}

	@Override
	public void run() {
		if (Tema1.removed.containsKey(article.getUuid())) {
			return;
		}

		if (Tema1.languages.containsKey(article.getLanguage())) {
			Tema1.languages.get(article.getLanguage()).add(article.getUuid());

			Tema1.setTopLanguage(new Pair<>(Tema1.languages.get(article.getLanguage()).size(), article.getLanguage()));
		}
	}
}
