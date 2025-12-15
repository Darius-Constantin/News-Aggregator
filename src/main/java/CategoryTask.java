public class CategoryTask extends NewsTask {
	public CategoryTask(Article article) {
		super(article);
	}

	@Override
	public void run() {
		if (Tema1.removed.containsKey(article.getUuid())) {
			return;
		}

		for (String category : article.getCategories()) {
			if (Tema1.categories.containsKey(category) && Tema1.categories.get(category).add(article.getUuid())) {
				Tema1.setTopCategory(new Pair<>(Tema1.categories.get(category).size(), category));
			}
		}
	}
}
