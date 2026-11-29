package org.example;

import java.util.*;

public class FlakyDetector {

    public static Set<String> failed(List<String> run) {
        return getResultsByStatus(run, Status.FAILED);
    }

    public static Set<String> passed(List<String> run) {
        return getResultsByStatus(run, Status.PASSED);
    }

    public static List<String> flaky(List<String> run1, List<String> run2) {
        Set<String> intersection = failed(run1);
        intersection.retainAll(passed(run2));
        return new ArrayList<>(intersection);
    }

    public static Map<String, Long> statusSummary(List<String> run) {
        Map<String, Long> summary = new HashMap<>();

        for (String line : run) {
            String[] words = line.split("\\|");
            String status = words[1];
            summary.merge(status, 1L, Long::sum);
        }

        return summary;
    }

    private static Set<String> getResultsByStatus(List<String> run, Status status) {
        Set<String> results = new HashSet<>();

        for (String line : run) {
            String[] words = line.split("\\|");

            if (status.name().equals(words[1])) {
                results.add(words[0]);
            }
        }

        return results;
    }
}
