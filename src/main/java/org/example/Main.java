package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<String> run1 = new ArrayList<>(List.of(
                "LoginTest|PASSED",
                "CreateTaskTest|FAILED",
                "CommentTest|FAILED",
                "LogoutTest|PASSED"
        ));

        List<String> run2 = new ArrayList<>(List.of(
                "LoginTest|PASSED",
                "CreateTaskTest|PASSED",
                "CommentTest|FAILED",
                "StatsTest|PASSED"
        ));

        List<List<String>> allRuns = new ArrayList<>(List.of(run1, run2));

        System.out.printf("Flaky-кандидаты: %s%n", FlakyDetector.flaky(run1, run2));

        for (int i = 0; i < allRuns.size(); i++) {
            System.out.printf("Прогон %d, сводка: %s%n", i + 1, FlakyDetector.statusSummary(allRuns.get(i)));
        }
    }
}