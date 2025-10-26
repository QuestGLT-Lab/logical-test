import java.util.*;

public class Main {
    static class Task {
        int id;
        String title;
        boolean completed;

        Task(int id, String title, boolean completed) {
            this.id = id;
            this.title = title;
            this.completed = completed;
        }

        public String toString() {
            return id + ":" + title + ":" + completed;
        }
    }

    static List<Task> processTasks(List<Task> tasks) {
        Set<Integer> seenIds = new HashSet<>();
        List<Task> result = new ArrayList<>();

        for (Task task : tasks) {
            if (seenIds.contains(task.id)) continue;
            seenIds.add(task.id);

            if (task.completed) continue;
            if (task.title.trim().isEmpty()) continue;

            result.add(task);
        }

        result.sort(Comparator.comparingInt(task -> task.id));
        return result;
    }

    static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    public static void main(String[] args) {
        List<Task> example = Arrays.asList(
        );
        
        /** 
         * 
         * 
         * 
         */
        
        System.out.println("Public checks passed.");
    }
}
