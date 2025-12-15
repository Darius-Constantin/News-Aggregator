abstract public class NewsTask implements Runnable {
	protected final Article article;

	public NewsTask(Article article) {
		this.article = article;
	}
}
