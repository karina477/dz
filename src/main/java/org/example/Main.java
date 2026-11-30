package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        List<Callable<TestResult>> tests = new ArrayList<>(List.of(
                fakeTest("1", 300, Status.PASSED),
                fakeTest("2", 400, Status.PASSED),
                fakeTest("3", 300, Status.FAILED),
                fakeTest("4", 300, Status.PASSED),
                fakeTest("5", 350, Status.PASSED),
                fakeTest("6", 300, Status.FAILED),
                fakeTest("7", 500, Status.PASSED),
                fakeTest("8", 300, Status.PASSED)
        ));

        ParallelRunner.run(tests);
    }

    static Callable<TestResult> fakeTest(String name, long durationMs, Status status) {
        return () -> {
            Thread.sleep(durationMs);
            return new TestResult(name, status, durationMs);
        };
    }
}