package org.example;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<TestResult> run = List.of(
                new TestResult("LoginTest",        Status.PASSED, 120),
                new TestResult("CreateTaskTest",   Status.PASSED, 940),
                new TestResult("UpdateStatusTest", Status.FAILED, 2100),
                new TestResult("CommentTest",      Status.PASSED, 380),
                new TestResult("DeleteTaskTest",   Status.FAILED, 760),
                new TestResult("StatsTest",        Status.SKIPPED, 0),
                new TestResult("LogoutTest",       Status.PASSED, 90)
        );

        printSummary(run);
    }

    private static void printSummary(List<TestResult> run){
        Map<Status, List<String>> result = run.stream()
                .collect(Collectors.groupingBy(
                        TestResult::status,
                        Collectors.mapping(TestResult::name, Collectors.toList()))
                );

        System.out.println("=== Сводка прогона ===");
        result.forEach((status, names) ->
                System.out.printf("%s (%d): %s%n", status, names.size(), String.join(", ", names)));

        String top = run.stream()
                .sorted(Comparator.comparing(TestResult::durationMs).reversed())
                .limit(3)
                .map(TestResult::name)
                .collect(Collectors.joining(", "));

        System.out.printf("Топ-3 долгих: %s%n", top);

        double average = run.stream()
                .filter(e -> e.status().equals(Status.PASSED))
                .collect(Collectors.averagingLong(TestResult::durationMs));

        System.out.printf("Среднее время прошедших: %.1f ms", average);
    }
}