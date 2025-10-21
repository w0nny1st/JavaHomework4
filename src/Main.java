import java.util.ArrayList;
import java.util.List;
import java.util.*;

public class Main {
    public static void main(java.lang.String[] args) {
        String[] planets = {"Марс", "Меркурий", "Венера", "Земля", "Нептун",
                "Венера", "Марс", "Юпитер", "Сатурн", "Уран", "Нептун"};

        List<String> uniquePlanets = new ArrayList<>();
        List<Integer> counts = new ArrayList<>();

        for (String planet : planets) {
            if (!uniquePlanets.contains(planet)) {
                uniquePlanets.add(planet);
            }
        }

        for (String uniquePlanet : uniquePlanets) {
            int count = 0;
            for (String planet : planets) {
                if (planet.equals(uniquePlanet)) {
                    count++;
                }
            }
            counts.add(count);
        }

        System.out.println("Уникальные планеты: " + uniquePlanets);
        System.out.println("Количество повторений: " + counts);
        System.out.println();
        System.out.println("===============================================");
        System.out.println();

        TelephoneDirectory phoneBook = new TelephoneDirectory();

        // Добавление записи
        phoneBook.add("Иванов","+7-123-456-78-90");
        phoneBook.add("Петров","+7-987-654-32-10");
        phoneBook.add("Иванов","+7-111-222-33-44");
        phoneBook.add("Сидоров","+7-555-666-77-88");

        // Поиск номера
        System.out.println("Иванов: "+phoneBook.get("Иванов"));
        System.out.println("Петров: "+phoneBook.get("Петров"));
        System.out.println("Несуществующий: "+phoneBook.get("Несуществующий"));

        // Вывод справочника
        System.out.println("\nВесь справочник:");
        phoneBook.printAll();
    }

    interface PhoneBook {
        void add(String surname, String phoneNumber);
        List<String> get(String surname);
    }

    static class TelephoneDirectory implements PhoneBook {
        private Map<String, List<String>> directory;

        public TelephoneDirectory() {
            this.directory = new HashMap<>();
        }

        @Override
        public void add(String surname, String phoneNumber) {
            // Если фамилии еще нет в справочнике, создаем новый список
            directory.putIfAbsent(surname, new ArrayList<>());
            // Добавляем номер телефона к фамилии
            directory.get(surname).add(phoneNumber);
        }

        @Override
        public List<String> get(String surname) {
            return directory.getOrDefault(surname, new ArrayList<>());
        }

        public void printAll() {
            for (Map.Entry<String, List<String>> entry : directory.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }
    }
}