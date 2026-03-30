public class Main {
    public static void main(String[] args) {
        MyVector vector = new MyVector();

        System.out.println("--- Додавання в кінець ---");
        vector.add("Перший");
        vector.add("Другий");
        vector.add("Третій");
        vector.print();

        System.out.println("\n--- Додавання в початок (індекс 0) ---");
        vector.add(0, "Старт");
        vector.print();

        System.out.println("\n--- Додавання в середину (індекс 2) ---");
        vector.add(2, "Медіум");
        vector.print();

        System.out.println("\n--- Отримання за індексом 3 ---");
        System.out.println("Елемент: " + vector.get(3));

        System.out.println("\n--- Видалення за індексом 1 ---");
        vector.remove(1);
        vector.print();

        System.out.println("\n--- Очищення ---");
        vector.clear();
        vector.print();
    }
}