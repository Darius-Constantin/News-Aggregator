public class PublishedTask extends NewsTask {

	public PublishedTask(Article article) {
		super(article);
	}

	@Override
	public void run() {
		if (Tema1.removed.containsKey(article.getUuid())) {
			return;
		}

		Tema1.articles.add(new Pair<>(article.getUuid(), article.getPublished()));

		Tema1.setMostRecentArticle(new Tuple<>(article.getPublished(), article.getUuid(), article.getUrl()));
	}
}
