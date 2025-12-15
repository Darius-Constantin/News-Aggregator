# News Aggregator

> A multithreaded Java application for parsing, analyzing, and aggregating large collections of articles, with a focus on performance, scalability, and correctness.

---

## Overview

This project implements a **parallel article processing pipeline** designed to efficiently parse, analyze, and aggregate large datasets of articles. The solution emphasizes practical concurrency patterns that are directly applicable in real-world, industry-like scenarios.

Key goals of the project:

- Maximize parallelism while maintaining correctness
- Minimize contention and synchronization overhead
- Evaluate scalability across different thread counts

The total implementation time was approximately **12 hours**.

---

## Parallelization Strategy

### Processing Pipeline

1. **Parallel File Parsing**
   Multiple threads concurrently extract files from a shared queue. Each thread parses all articles contained in a file.

2. **Barrier Synchronization**
   A `CyclicBarrier` ensures that all parsing threads complete before analysis begins.

3. **Article Analysis & Aggregation**
   Analysis tasks generated during parsing are stored in a concurrent queue and executed until the queue is exhausted.

🔍 **Keyword Extraction Detail**
For keyword collection, each article’s text is split into chunks of **512 characters**. If a chunk boundary falls in the middle of a word, the chunk is extended to include the full word, ensuring correctness.

---

### Synchronization Mechanisms

The following concurrency utilities and mechanisms are used:

- `synchronized` setters for aggregating shared report data
- `AtomicInteger` for instantly computable values (e.g. unique vs. duplicate article counts)
- `ConcurrentHashMap` and concurrent `Set` via `ConcurrentHashMap.newKeySet()`
- `ConcurrentLinkedDeque`, used as a **stack** to manage tasks
  *(the last 5 tasks are guaranteed to be output file writing tasks)*
- `CyclicBarrier` for phase synchronization

---

### Correctness

- Each task operates on **independent data**, ensuring no article is processed more than once
- Synchronization mechanisms prevent race conditions and incorrect overwrites
- All constraints and requirements defined in the assignment specification are respected

---

### Efficiency

Once file parsing is complete, the workload is divided into **small, fine-grained tasks**, which helps maximize CPU utilization. The absence of long-running tasks prevents threads from idling at synchronization barriers.

---

## Performance & Scalability Analysis

### Test Environment

- **CPU:** AMD Ryzen 7 7800X3D (8 cores)
- **Memory:** 8 GB RAM
- **Environment:** WSL2
- **Java:** OpenJDK 25.0.1

### Dataset

- **Articles:** 89,213 (unique + duplicates)
- **Files:** 13,789

---

### Benchmark Results

Execution time was measured three times for each thread count, and the average was used to compute speedup and efficiency.

| Threads | Time #1 (s) | Time #2 (s) | Time #3 (s) | Avg (s) | Speedup | Efficiency |
|--------:|------------:|------------:|------------:|--------:|--------:|-----------:|
| 1 | 17.254 | 16.517 | 17.330 | 17.034 | 1.000 | 1.000 |
| 2 | 8.766 | 9.162 | 9.271 | 9.066 | 1.879 | 0.939 |
| 3 | 7.203 | 7.157 | 6.913 | 7.091 | 2.402 | 0.801 |
| 4 | 5.452 | 5.625 | 6.084 | 5.720 | 2.978 | 0.744 |
| 5 | 5.431 | 5.318 | 4.778 | 5.176 | 3.291 | 0.658 |
| 6 | 4.661 | 4.370 | 5.002 | 4.678 | 3.641 | 0.607 |
| 7 | 4.520 | 4.153 | 4.256 | 4.310 | 3.952 | 0.565 |
| 8 | 3.989 | 4.256 | 4.015 | 4.087 | 4.168 | 0.521 |

---

### Analysis & Conclusions

- Speedup improves significantly up to **~6 threads**
- Beyond this point, gains diminish and efficiency drops
- Around **8 threads**, performance curves begin to flatten

**Primary limiting factors:**

1. **Synchronization overhead**, which grows with thread count
2. **I/O and sorting costs**
   - File reading is only partially parallelized
   - Output file writing is fully sequential and handled by the main thread

Although article analysis itself scales well, I/O and sorting dominate execution time as the dataset grows.

🧠 **Conclusion:**
On the tested system, the optimal trade-off between performance and efficiency is achieved with **6 threads**.

---

## Notes & Future Work

- Parallelize input file parsing, such that a single files can be split into smaller parsing tasks
- Parallelize output file writing to further improve scalability
- Explore task batching strategies to reduce synchronization overhead
- Evaluate performance on larger datasets and different hardware configurations

---

## Author

**Darius Constantin**

* [gitHub/Darius-Constantin](https://github.com/Darius-Constantin)
