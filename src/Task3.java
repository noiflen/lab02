import java.util.*;

class Human implements Comparable<Human> {
    String name;
    String lastName;
    int age;

    public Human(String name, String lastName, int age) {
        this.name = name;
        this.lastName = lastName;
        this.age = age;
    }

    @Override
    public int compareTo(Human other) {
        return Integer.compare(this.age, other.age);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Human other = (Human) obj;

        return this.age == other.age &&
                Objects.equals(this.name, other.name) &&
                Objects.equals(this.lastName, other.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, lastName, age);
    }

    @Override
    public String toString() {
        return lastName + " " + name + " (" + age + " лет)";
    }
}

class HumanComparatorByLastName implements Comparator<Human> {
    @Override
    public int compare(Human h1, Human h2) {
        return h1.lastName.compareTo(h2.lastName);
    }
}

public class Task3 {
    public static void main(String[] args) {
        run();
    }

    public static void run() {
        System.out.println("задание 3");

        List<Human> list = new ArrayList<>();
        list.add(new Human("Ivan", "Ivanov", 20));
        list.add(new Human("Petr", "Petrov", 19));
        list.add(new Human("Anna", "Sidorova", 20));
        list.add(new Human("Ivan", "Ivanov", 20));
        list.add(new Human("Alex", "Ivanov", 25));

        System.out.println("\n2. HashSet (порядок случайный, без полных дубликатов):");
        System.out.println(new HashSet<>(list));

        System.out.println("\n3. LinkedHashSet (порядок добавления, без полных дубликатов):");
        System.out.println(new LinkedHashSet<>(list));

        System.out.println("\n4. TreeSet (сортировка по возрасту из compareTo):");
        System.out.println(new TreeSet<>(list));

        System.out.println("\n5. TreeSet с компаратором по фамилии:");
        TreeSet<Human> setByLastName = new TreeSet<>(new HumanComparatorByLastName());
        setByLastName.addAll(list);
        System.out.println(setByLastName);

        System.out.println("\n6. TreeSet с анонимным компаратором по возрасту:");
        TreeSet<Human> setByAgeAnon = new TreeSet<>(new Comparator<Human>() {
            @Override
            public int compare(Human h1, Human h2) {
                return Integer.compare(h1.age, h2.age);
            }
        });
        setByAgeAnon.addAll(list);
        System.out.println(setByAgeAnon);
    }
}
