package org.example;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.*;

public class ParallelRunner {

    public static void run(Collection<? extends Callable<TestResult>> tests) throws InterruptedException {
        List<TestResult> testResults;
        long time = 0;
        try (ExecutorService fixed = Executors.newFixedThreadPool(4)) {
            long startTime = System.nanoTime();
            testResults = fixed.invokeAll(tests).stream()
                    .map(ParallelRunner::getResult)
                    .toList();
            time = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startTime);
        }

        long countPassed = 0;
        long countFailed = 0;
        for (TestResult testResult : testResults) {
            if (testResult.status() == Status.PASSED) {
                countPassed++;
            } else {
                countFailed++;
            }
        }

        System.out.printf("Прошло: %d, упало: %d%n", countPassed, countFailed);

        long sum = testResults.stream()
                .mapToLong(TestResult::durationMs)
                .sum();

        System.out.printf("Суммарное время тестов: %d ms%n", sum);
        System.out.printf("Реальное время прогона: %d ms%n", time);
        System.out.printf("Параллельность сэкономила: %d ms", sum - time);
    }

    private static TestResult getResult(Future<TestResult> future) {
        try {
            return future.get();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
}
