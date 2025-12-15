import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.BrokenBarrierException;

public class AggregateWorker extends Thread {
	private final int threadID;

	public AggregateWorker(int id) {
		threadID = id;
	}

	public void run() {
		ObjectMapper mapper = new ObjectMapper();
		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

		String filepath;
		while ((filepath = Tema1.articlesPaths.poll()) != null) {
			try {
				Article[] articles = mapper.readValue(new File(filepath), Article[].class);
				for (Article article : articles) {
					boolean duplicate = false;

					if (Tema1.uuids.putIfAbsent(article.getUuid(), true) != null) {
						if (Tema1.removed.putIfAbsent(article.getUuid(), true) == null) {
							Tema1.uniqueCount.decrementAndGet();
							Tema1.duplicateCount.incrementAndGet();
						}
						Tema1.duplicateCount.incrementAndGet();

						duplicate = true;
					}

					String duplicateTitleUUID = Tema1.titleToUUID.putIfAbsent(article.getTitle(), article.getUuid());
					if (duplicateTitleUUID != null && !duplicateTitleUUID.equals(article.getUuid())) {
						if (Tema1.removed.putIfAbsent(duplicateTitleUUID, true) == null) {
							Tema1.uniqueCount.decrementAndGet();
							Tema1.duplicateCount.incrementAndGet();
						}

						if (Tema1.removed.putIfAbsent(article.getUuid(), true) == null) {
							Tema1.duplicateCount.incrementAndGet();
						}

						duplicate = true;
					}

					if (!duplicate) {
						Tema1.uniqueCount.getAndIncrement();
						Tema1.tasks.push(new CategoryTask(article));
						Tema1.tasks.push(new LanguageTask(article));
						Tema1.tasks.push(new PublishedTask(article));
						Tema1.tasks.push(new AuthorTask(article));
						if (article.getLanguage().equals("english")) {
							for (int i = 0; i < article.getText().length();) {
								KeywordTask task = new KeywordTask(article, i, i + 512);
								i = task.getEnd();
								Tema1.tasks.push(task);
							}
						}
					}
				}
			} catch (IOException e) {
				System.err.println("Error reading file " + filepath);
				System.err.println(e.getMessage());
				return;
			}
		}

		try {
			Tema1.barrier.await();
		} catch (InterruptedException | BrokenBarrierException e) {
			throw new RuntimeException(e);
		}

		while (!Tema1.tasks.isEmpty()) {
			Tema1.tasks.pop().run();
		}
	}
}
