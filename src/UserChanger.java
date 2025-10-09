import java.util.*;

public final class UserChanger {
    private UserChanger() {}

    public static List<User> uniqueAndSorted(Collection<User> users) {
        if (users == null || users.isEmpty()) {
            return Collections.emptyList();
        }

        TreeSet<User> set = new TreeSet<>(
                Comparator.comparingInt(User::getAge)
                        .thenComparing(User::getName, Comparator.nullsFirst(String::compareTo))
        );
        set.addAll(users);
        return new ArrayList<>(set);
    }

    public static Optional<User> findOldest(Collection<User> users) {
        if (users == null || users.isEmpty()) {
            return Optional.empty();
        }

        List<User> sorted = uniqueAndSorted(users);
        if (sorted.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(sorted.get(sorted.size() - 1));
    }
}

