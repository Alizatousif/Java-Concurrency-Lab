# Java Concurrency & GitHub Integration (Lab #07)

## Overview
This repository contains the implementation for **Open-Ended Lab #07**, demonstrating version control workflows using GitHub and Eclipse EGit alongside Java multithreading, thread lifecycle management, inter-thread communication, explicit locking (`ReentrantLock`), and file-based thread logging.

## Project Structure
* `lab7/src/lab7/MultithreadingDemo.java` — Demonstrates concurrent thread execution and lifecycle control (`start()`, `sleep()`, graceful stop, and `join()`).
* `lab7/src/lab7/ProducerConsumer.java` — Implements the Producer–Consumer pattern using `synchronized` blocks, `wait()`, and `notify()`/`notifyAll()` for thread-safe inter-thread communication.
* `lab7/src/lab7/LockDemo.java` — Demonstrates fine-grained thread locking using `java.util.concurrent.locks.ReentrantLock` with `try-finally` blocks.
* `lab7/src/lab7/ThreadLogger.java` — Records thread lifecycle events and shared-resource access logs to a file (`thread_log.txt`).

## Key Concepts Implemented
* **Version Control (Git & GitHub):** Repository setup, Eclipse EGit integration, staging, committing, pushing, pulling remote changes, and merge resolution.
* **Thread Lifecycle & Coordination:** Managing concurrent worker threads using `start()`, `sleep()`, `join()`, and safe termination flags.
* **Synchronization & Locks:** Preventing race conditions using `synchronized` monitors, `wait()`/`notify()`, and `ReentrantLock`.
* **Execution Logging:** Persisting timestamped thread operations to `thread_log.txt` for execution analysis.

## How to Run
1. Clone this repository into your Eclipse IDE workspace (`File` → `Import` → `Git` → `Projects from Git`).
2. Open the `lab7` project and navigate to `src/lab7/`.
3. Right-click any class (`MultithreadingDemo.java`, `ProducerConsumer.java`, `LockDemo.java`, or `ThreadLogger.java`) and select **Run As → Java Application**.
