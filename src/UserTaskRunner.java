import java.util.*;

public class UserTaskRunner {
    public static void main(String[] args) {

        List<User> users = Arrays.asList(
                new User("Иван", 25),
                new User("Пётр", 30),
                new User("Мария", 22),
                new User("Иван", 25),
                new User("Анна", 31),
                new User("Борис", 33),
                new User("Пётр", 30)
        );

        List<User> uniqueSorted = UserChanger.uniqueAndSorted(users);
        System.out.println("После удаления дублей и сортировки:");
        for (User u : uniqueSorted) {
            System.out.println(u);
        }

        Optional<User> oldest = UserChanger.findOldest(users);
        System.out.println();
        if (oldest.isPresent()) {
            System.out.println("Самый старший: " + oldest.get());
        } else {
            System.out.println("Коллекция пуста");
        }
    }
}

