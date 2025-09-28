# Multithreading in Java: From Scratch to Advanced

---

## Multithreading
Multithreading is the ability of a CPU, or a single core in a multi-core processor, to execute multiple threads concurrently. In Java, multithreading allows multiple parts of a program to run simultaneously, making better use of system resources and improving performance.

**Example:**
```java
class HelloThread extends Thread {
    public void run() {
        System.out.println("Hello from thread " + Thread.currentThread().getName());
    }
}

public class Main {
    public static void main(String[] args) {
        HelloThread t1 = new HelloThread();
        HelloThread t2 = new HelloThread();
        t1.start();
        t2.start();
    }
}
```

---

## Table of Contents
1. [Introduction to Multithreading](#introduction-to-multithreading)
2. [Creating Threads](#creating-threads)
    - [Extending Thread Class](#extending-thread-class)
    - [Implementing Runnable Interface](#implementing-runnable-interface)
3. [Thread Lifecycle](#thread-lifecycle)
4. [Thread Methods](#thread-methods)
5. [Thread Priorities](#thread-priorities)
6. [Synchronization](#synchronization)
    - [Synchronized Methods](#synchronized-methods)
    - [Synchronized Blocks](#synchronized-blocks)
7. [Inter-Thread Communication](#inter-thread-communication)
8. [Deadlock](#deadlock)
9. [Thread Pools (Executor Framework)](#thread-pools-executor-framework)
10. [Concurrency Utilities](#concurrency-utilities)
    - [Locks](#locks)
    - [Atomic Variables](#atomic-variables)
    - [CountDownLatch, CyclicBarrier, Semaphore](#countdownlatch-cyclicbarrier-semaphore)
11. [Fork/Join Framework](#forkjoin-framework)
12. [Best Practices and Common Pitfalls](#best-practices-and-common-pitfalls)
13. [Callable and Future](#callable-and-future)

---

## Introduction to Multithreading
Multithreading is a Java feature that allows concurrent execution of two or more parts of a program for maximum utilization of CPU. Each part is called a thread.

**Benefits:**
- Efficient CPU utilization
- Resource sharing
- Improved application performance

---

### Creating Threads
There are two primary ways to create a thread in Java:
1. **Extending the Thread class**:
```java
class MyThread extends Thread {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Thread: " + i);
        }
    }
}
public class Main {
    public static void main(String[] args) {
        MyThread thread = new MyThread();
        thread.start(); // Start the thread
    }
}
```
2. **Implementing the Runnable interface**:
```java
class MyRunnable implements Runnable {
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Runnable: " + i);
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Thread thread = new Thread(new MyRunnable());
        thread.start(); // Start the thread
    }
}
```
---

### Thread Lifecycle
A thread in Java goes through several states during its lifecycle:
1. **New**: The thread is created but not yet started.
2. **Runnable**: The thread is ready to run and is waiting for CPU time.
3. **Running**: The thread is currently executing.
4. **Blocked/Waiting**: The thread is waiting for a resource or another thread to complete.
5. **Terminated**: The thread has completed its execution or has been terminated.
6. **Timed Waiting**: The thread is waiting for a specified amount
7. **Dead**: The thread has finished execution and cannot be restarted.
8. **Sleeping**: The thread is temporarily inactive for a specified period.
9. **Suspended**: The thread is paused and can be resumed later.
10. **Resumed**: The thread is resumed from a suspended state.
11. **Interrupted**: The thread has been interrupted, typically by another thread.
12. **Yielding**: The thread voluntarily gives up the CPU to allow other threads to execute.
    ![Thread Lifecycle](https://docs.oracle.com/javase/tutorial/essential/concurrency/images/lifecycle.gif

![Thread Lifecycle](https://docs.oracle.com/javase/tutorial/essential/concurrency/images/lifecycle.gif)

---

### Thread Methods
Java provides several methods in the `Thread` class to manage threads:
- `start()`: Starts the thread and calls the `run()` method.
- `run()`: Contains the code that constitutes the new thread.
- `sleep(long millis)`: Pauses the thread for a specified time.
- `join()`: Waits for a thread to die.
- `interrupt()`: Interrupts a thread that is in a waiting or sleeping state.
- `isInterrupted()`: Tests whether the thread has been interrupted.
- `setPriority(int newPriority)`: Sets the priority of the thread.
- `getPriority()`: Gets the priority of the thread.
- `isAlive()`: Checks if the thread is still running.
- `yield()`: Causes the currently executing thread to pause and allow other threads to execute.
- `currentThread()`: Returns a reference to the currently executing thread object.
- `setName(String name)`: Sets the name of the thread.
- `getName()`: Returns the name of the thread.
- `getId()`: Returns the unique identifier of the thread.
- `setDaemon(boolean on)`: Marks the thread as a daemon thread.
- `isDaemon()`: Checks if the thread is a daemon thread.
- `getState()`: Returns the state of the thread.
- `holdsLock(Object obj)`: Tests if the current thread holds the monitor lock for the specified object.
- `dumpStack()`: Prints the stack trace of the current thread to the standard error stream.
- `setUncaughtExceptionHandler(Thread.UncaughtExceptionHandler eh)`: Sets the default handler invoked when a thread abruptly terminates due to an uncaught exception.
- `getUncaughtExceptionHandler()`: Returns the default handler invoked when a thread abruptly terminates due to an uncaught exception.
- `enumerate(Thread[] tarray)`: Copies every active thread into the specified array.
- `activeCount()`: Returns an estimate of the number of active threads in the current thread's thread group.


**Example:**
```java
Thread t = new Thread(() -> {
    try {
        Thread.sleep(1000);
        System.out.println("Thread woke up");
    } catch (InterruptedException e) {
        System.out.println("Thread interrupted");
    }
});
t.start();
t.join();
```

---

## Thread Priorities
Threads can have priorities (1 to 10). Higher priority threads are scheduled before lower priority ones.
```java
Thread t = new Thread(() -> {});
t.setPriority(Thread.MAX_PRIORITY); // 10
```

---

### Thread Synchronization
When multiple threads access shared resources, it can lead to data inconsistency. To prevent this, Java provides synchronization mechanisms:
1. **Synchronized Methods**: You can declare a method as synchronized to ensure that only one thread can execute it at a time.
```java
class Counter {
    private int count = 0;
    public synchronized void increment() {
        count++;
    }
    public int getCount() {
        return count;
    }
}
```
2. **Synchronized Blocks**: You can also synchronize a specific block of code within a method.
```java
public void increment() {
    synchronized(this) {
        count++;
    }
}
```
3. **Static Synchronization**: You can synchronize static methods to lock on the class object.
```java
public static synchronized void staticIncrement() {
    staticCount++;
}
```
4. **Reentrant Locks**: Java provides `ReentrantLock` in the `java.util.concurrent.locks` package for more advanced locking mechanisms.
```java
import java.util.concurrent.locks.ReentrantLock;
class Counter {
    private int count = 0;
    private final ReentrantLock lock = new ReentrantLock();
    public void increment() {
        lock.lock();
        try {
            count++;
        } finally {
            lock.unlock();
        }
    }
    public int getCount() {
        return count;
    }
}
```

**Difference between Synchronised and ReentrantLock:**

| Feature                | Synchronized                     | ReentrantLock                   |
|------------------------|----------------------------------|---------------------------------|
| Locking Mechanism      | Implicit (built-in)              | Explicit (requires lock/unlock) |
| Flexibility            | Less flexible                    | More flexible (tryLock, lockInterruptibly) |
| Condition Variables    | No support                       | Supports multiple condition variables |
| Performance            | May have more overhead           | Generally better performance in high contention scenarios |



---

## Inter-Thread Communication
Threads can communicate using `wait()`, `notify()`, and `notifyAll()`.
```java
class Shared {
    synchronized void printEven(int num) throws InterruptedException {
        if (num % 2 != 0) wait();
        System.out.println(num);
        notify();
    }
}
```

---

## Deadlock
Occurs when two or more threads are blocked forever, each waiting for the other.
```java
class A {
    synchronized void methodA(B b) {
        b.last();
    }
    synchronized void last() {}
}
class B {
    synchronized void methodB(A a) {
        a.last();
    }
    synchronized void last() {}
}
```
**How to Avoid Deadlock:**
- Always acquire locks in a fixed order.
- Use tryLock with timeout.

---

## ExecutorService
`ExecutorService` is a framework for managing a pool of threads. It simplifies thread management and improves performance by reusing threads.

**Example:**
```java
import java.util.concurrent.*;
ExecutorService executor = Executors.newFixedThreadPool(2);
executor.submit(() -> System.out.println("Task 1"));
executor.submit(() -> System.out.println("Task 2"));
executor.shutdown();
```

---

## Concurrency Utilities
### Locks
```java
import java.util.concurrent.locks.*;
Lock lock = new ReentrantLock();
lock.lock();
try {
    // critical section
} finally {
    lock.unlock();
}
```

### Atomic Variables
```java
import java.util.concurrent.atomic.AtomicInteger;
AtomicInteger count = new AtomicInteger(0);
count.incrementAndGet();
```

### CountDownLatch, CyclicBarrier, Semaphore
```java
import java.util.concurrent.CountDownLatch;
CountDownLatch latch = new CountDownLatch(1);
new Thread(() -> {
    // ...
    latch.countDown();
}).start();
latch.await();
```

---

## Fork/Join Framework
Used for parallelism in Java 7+.
```java
import java.util.concurrent.*;
class MyTask extends RecursiveTask<Integer> {
    protected Integer compute() {
        // ...
        return 1;
    }
}
ForkJoinPool pool = new ForkJoinPool();
pool.invoke(new MyTask());
```

---

## Daemon Threads
Daemon threads are background threads that do not prevent the JVM from exiting when all user threads finish. They are typically used for tasks like garbage collection.

**Example:**
```java
Thread daemonThread = new Thread(() -> {
    while (true) {
        System.out.println("Daemon running");
        try { Thread.sleep(500); } catch (InterruptedException e) { break; }
    }
});
daemonThread.setDaemon(true);
daemonThread.start();
```

---

## ThreadLocal
`ThreadLocal` provides thread-local variables, ensuring each thread has its own independent instance.

**Example:**
```java
ThreadLocal<Integer> threadLocal = new ThreadLocal<>();
threadLocal.set(100);
System.out.println(threadLocal.get()); // Output: 100
```

---

## Volatile Keyword
The `volatile` keyword ensures visibility of changes to variables across threads. It prevents threads from caching variables locally.

**Example:**
```java
volatile boolean running = true;
Thread t = new Thread(() -> {
    while (running) {
        // do work
    }
});
```

---

## Thread Interruption
Threads can be interrupted using `interrupt()`. The interrupted thread can check its status with `isInterrupted()` or handle `InterruptedException`.

**Example:**
```java
Thread t = new Thread(() -> {
    while (!Thread.currentThread().isInterrupted()) {
        // do work
    }
});
t.start();
t.interrupt();
```

---

## Thread Safety
Thread safety ensures that shared data is accessed and modified correctly when multiple threads are involved. Use synchronization, locks, or thread-safe collections.

**Example:**
```java
import java.util.concurrent.atomic.AtomicInteger;
AtomicInteger safeCount = new AtomicInteger(0);
safeCount.incrementAndGet();
```

---

## Starvation and Livelock
- **Starvation:** A thread never gets CPU time because other threads monopolize resources.
- **Livelock:** Threads keep changing state in response to each other but never make progress.

**Example (Livelock):**
```java
class LivelockDemo {
    private volatile boolean flag = true;
    public void run() {
        while (flag) {
            // Both threads keep yielding to each other
            Thread.yield();
        }
    }
}
```

---

## ThreadGroup
Thread groups allow you to manage multiple threads as a single unit. Their use is discouraged in favor of higher-level concurrency utilities.

**Example:**
```java
ThreadGroup group = new ThreadGroup("MyGroup");
Thread t1 = new Thread(group, () -> {});
Thread t2 = new Thread(group, () -> {});
t1.start(); t2.start();
```

---

## Fork/Join Framework (Expanded Example)
The Fork/Join framework is used for parallelism in Java 7+.

**Example:**
```java
import java.util.concurrent.*;
class SumTask extends RecursiveTask<Integer> {
    int[] arr; int start, end;
    SumTask(int[] arr, int start, int end) {
        this.arr = arr; this.start = start; this.end = end;
    }
    protected Integer compute() {
        if (end - start <= 2) {
            int sum = 0;
            for (int i = start; i < end; i++) sum += arr[i];
            return sum;
        } else {
            int mid = (start + end) / 2;
            SumTask left = new SumTask(arr, start, mid);
            SumTask right = new SumTask(arr, mid, end);
            left.fork();
            return right.compute() + left.join();
        }
    }
}
int[] arr = {1,2,3,4,5,6};
ForkJoinPool pool = new ForkJoinPool();
int result = pool.invoke(new SumTask(arr, 0, arr.length));
System.out.println(result); // Output: 21
```

---

## Callable and Future

Java's `Callable` interface is similar to `Runnable`, but it can return a result and throw checked exceptions. `Future` represents the result of an asynchronous computation and provides methods to check if the computation is complete, wait for its completion, and retrieve the result.

**Key Differences:**
- `Runnable` does not return a result or throw checked exceptions.
- `Callable` returns a result and can throw checked exceptions.

**Example:**
```java
import java.util.concurrent.*;

public class CallableFutureExample {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Callable<Integer> task = () -> {
            Thread.sleep(1000);
            return 42;
        };
        Future<Integer> future = executor.submit(task);
        System.out.println("Task submitted, waiting for result...");
        Integer result = future.get(); // Blocks until result is available
        System.out.println("Result: " + result); // Output: Result: 42
        executor.shutdown();
    }
}
```

**Explanation:**
- The `Callable` task returns an integer after sleeping for 1 second.
- The `Future` object allows you to retrieve the result once the computation is complete.
- You can also use `future.isDone()` to check if the task is finished, or `future.cancel(true)` to cancel it.

---

## Best Practices and Common Pitfalls (Expanded)
- Always release locks in `finally` blocks.
- Avoid deadlocks by ordering lock acquisition.
- Use thread-safe collections (e.g., `ConcurrentHashMap`).
- Prefer higher-level concurrency utilities over low-level synchronization.
- Minimize shared mutable state.
- Use `volatile` for flags shared between threads.
- Avoid using `Thread.stop()`, `Thread.suspend()`, and `Thread.resume()` as they are unsafe.
- Use thread pools for managing large numbers of threads.

---

**Happy Learning!**
