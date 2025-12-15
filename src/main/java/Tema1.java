import java.io.File;
import java.io.FileNotFoundException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Set;

public class Tema1 {
	static CyclicBarrier barrier;

	static ConcurrentLinkedQueue<String> articlesPaths = new ConcurrentLinkedQueue<>();

	static HashMap<String, Set<String>> categories = new HashMap<>();
	static HashMap<String, Set<String>> languages = new HashMap<>();
	static HashSet<String> linkingWords = new HashSet<>();

	static ConcurrentHashMap<String, Boolean> uuids = new ConcurrentHashMap<>();
	static ConcurrentHashMap<String, String> titleToUUID = new ConcurrentHashMap<>();
	static ConcurrentHashMap<String, Boolean> removed = new ConcurrentHashMap<>();

	static ConcurrentLinkedDeque<Runnable> tasks = new ConcurrentLinkedDeque<>();

	static Set<Pair<String, String>> articles
			= ConcurrentHashMap.newKeySet();
	static ConcurrentHashMap<String, Set<String>> keywordsInArticles = new ConcurrentHashMap<>();
	static ConcurrentHashMap<String, Integer> authors = new ConcurrentHashMap<>();

	static public AtomicInteger duplicateCount = new AtomicInteger(0);
	static public AtomicInteger uniqueCount = new AtomicInteger(0);
	static public Pair<Integer, String> bestAuthor = null;
	static public Pair<Integer, String> topLanguage = null;
	static public Pair<Integer, String> topCategory = null;
	static public Tuple<String, String, String> mostRecentArticle = null;
	static public Pair<Integer, String> topKeyword = null;

	public static synchronized void setBestAuthor(Pair<Integer, String> bestAuthor) {
		if (Tema1.bestAuthor == null) {
			Tema1.bestAuthor = bestAuthor;
			return;
		}

		int cmp = bestAuthor.getA().compareTo(Tema1.bestAuthor.getA());
		if (cmp == 0) {
			cmp = bestAuthor.getB().compareTo(Tema1.bestAuthor.getB());
			if (cmp < 0) {
				Tema1.bestAuthor = bestAuthor;
			}
		} else {
			if (cmp > 0) {
				Tema1.bestAuthor = bestAuthor;
			}
		}
	}

	public static synchronized void setTopLanguage(Pair<Integer, String> topLanguage) {
		if (Tema1.topLanguage == null) {
			Tema1.topLanguage = topLanguage;
			return;
		}

		int cmp = topLanguage.getA().compareTo(Tema1.topLanguage.getA());
		if (cmp == 0) {
			cmp = topLanguage.getB().compareTo(Tema1.topLanguage.getB());
			if (cmp < 0) {
				Tema1.topLanguage = topLanguage;
			}
		} else {
			if (cmp > 0) {
				Tema1.topLanguage = topLanguage;
			}
		}
	}

	public static synchronized void setTopCategory(Pair<Integer, String> topCategory) {
		if (Tema1.topCategory == null) {
			Tema1.topCategory = topCategory;
			return;
		}

		int cmp = topCategory.getA().compareTo(Tema1.topCategory.getA());
		if (cmp == 0) {
			cmp = topCategory.getB().compareTo(Tema1.topCategory.getB());
			if (cmp < 0) {
				Tema1.topCategory = topCategory;
			}
		} else {
			if (cmp > 0) {
				Tema1.topCategory = topCategory;
			}
		}
	}

	public static synchronized void setMostRecentArticle(Tuple<String, String, String> mostRecentArticle) {
		if (Tema1.mostRecentArticle == null) {
			Tema1.mostRecentArticle = mostRecentArticle;
			return;
		}

		int cmp = Tema1.mostRecentArticle.getA().compareTo(mostRecentArticle.getA());
		if (cmp == 0) {
			cmp = Tema1.mostRecentArticle.getB().compareTo(mostRecentArticle.getB());
		}
		if (cmp < 0) {
			Tema1.mostRecentArticle = mostRecentArticle;
		}
	}

	public static synchronized void setTopKeyword(Pair<Integer, String> topKeyword) {
		if (Tema1.topKeyword == null) {
			Tema1.topKeyword = topKeyword;
			return;
		}

		if (topKeyword.getA() > Tema1.topKeyword.getA()) {
			Tema1.topKeyword = topKeyword;
		}
	}

	public static void main(String[] args) throws InterruptedException {
		if (args.length != 3) {
			System.err.println("Usage: java Tema1 <number_of_threads> <articles_file> <auxiliary_file>");
			return;
		}

		int number_of_threads = Integer.parseInt(args[0]);
		barrier = new CyclicBarrier(number_of_threads);

		File articleFile = new File(args[1]);
		try (Scanner scanner = new Scanner(articleFile)) {
			Path articlesListDirectory = Paths.get(args[1]).getParent();
			int number_of_files = scanner.nextInt();
			scanner.nextLine();
			for (int i = 0; i < number_of_files; i++) {
				articlesPaths.add(articlesListDirectory.resolve(scanner.nextLine()).normalize().toString());
			}
		} catch (FileNotFoundException e) {
			System.err.println("Articles file not found.");
			return;
		}

		File auxiliaryFile = new File(args[2]);
		try (Scanner scanner = new Scanner(auxiliaryFile)) {
			Path auxiliaryListDirectory = Paths.get(args[2]).getParent();
			int number_of_files = scanner.nextInt();
			scanner.nextLine();

			String line = scanner.nextLine();
			if (line.contains("languages.txt")) {
				File languagesFile = new File(auxiliaryListDirectory.resolve(line).normalize().toString());
				try (Scanner languagesScanner = new Scanner(languagesFile)) {
					int number_of_languages = languagesScanner.nextInt();
					languagesScanner.nextLine();
					for (int j = 0; j < number_of_languages; j++) {
						languages.put(languagesScanner.nextLine(), ConcurrentHashMap.newKeySet());
					}
				} catch (FileNotFoundException e) {
					System.err.println("Languages file not found.");
				}
			}

			line = scanner.nextLine();
			if (line.contains("categories.txt")) {
				File categoriesFile = new File(auxiliaryListDirectory.resolve(line).normalize().toString());
				try (Scanner categoriesScanner = new Scanner(categoriesFile)) {
					int number_of_categories = categoriesScanner.nextInt();
					categoriesScanner.nextLine();
					for (int j = 0; j < number_of_categories; j++) {
						categories.put(categoriesScanner.nextLine(), ConcurrentHashMap.newKeySet());
					}
				} catch (FileNotFoundException e) {
					System.err.println("Categories file not found.");
				}
			}

			line = scanner.nextLine();
			if (line.contains("english_linking_words.txt")) {
				File linkingWordsFile = new File(auxiliaryListDirectory.resolve(line).normalize().toString());
				try (Scanner linkingWordsScanner = new Scanner(linkingWordsFile)) {
					int number_of_words = linkingWordsScanner.nextInt();
					linkingWordsScanner.nextLine();
					for (int j = 0; j < number_of_words; j++) {
						linkingWords.add(linkingWordsScanner.nextLine());
					}
				} catch (FileNotFoundException e) {
					System.err.println("English linking words file not found.");
				}
			}
		} catch (FileNotFoundException e) {
			System.err.println("Auxiliary file not found.");
		}

		tasks.push(new CategoryWriterTask());
		tasks.push(new LanguageWriterTask());
		tasks.push(new AllArticlesWriterTask());
		tasks.push(new KeywordsWriterTask());
		tasks.push(new ReportWriterTask());

		AggregateWorker[] threads = new AggregateWorker[number_of_threads];
		for (int i = 0; i < number_of_threads; i++) {
			threads[i] = new AggregateWorker(i);
			threads[i].start();
		}

		for (int i = 0; i < number_of_threads; i++) {
			threads[i].join();
		}
	}
}
