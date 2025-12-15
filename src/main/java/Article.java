import java.util.ArrayList;

public class Article {
	private String uuid;
	private String url;
	private String title;
	private String author;
	private String text;
	private String published;
	private String language;
	private ArrayList<String> categories;

	public String getUuid() { return uuid; }
	public void setUuid(String uuid) { this.uuid = uuid; }

	public String getUrl() { return url; }
	public void setUrl(String url) { this.url = url; }

	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }

	public String getAuthor() { return author; }
	public void setAuthor(String author) { this.author = author; }

	public String getText() { return text; }
	public void setText(String text) { this.text = text; }

	public String getPublished() { return published; }
	public void setPublished(String published) { this.published = published; }

	public String getLanguage() { return language; }
	public void setLanguage(String language) { this.language = language; }

	public ArrayList<String> getCategories() { return categories; }
	public void setCategories(ArrayList<String> categories) { this.categories = categories; }
}
