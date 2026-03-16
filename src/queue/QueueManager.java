package queue;

import java.util.*;

public class QueueManager {

    private Set<Integer> counters = new HashSet<>();

    public void addCounter(int counterNo) {
        counters.add(counterNo);
        System.out.println("Counter " + counterNo + " added.");
    }

    public boolean isValidCounter(int counterNo) {
        return counters.contains(counterNo);
    }

    public void showCounters() {

        System.out.println("Active Counters:");

        for (int c : counters)
            System.out.println("Counter " + c);

        if (counters.isEmpty())
            System.out.println("No counters added yet.");
    }

    public Set<Integer> getCounters() {
        return counters;
    }
}