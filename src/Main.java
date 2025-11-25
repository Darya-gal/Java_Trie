// Проверка работы Trie + интерактивный режим
/*План:
 1. Сначала создаётся объект Trie и в него вставляется набор тестовых слов с помощью метода insert().
    Строится само префиксное дерево, каждая буква создаёт переход в массиве child.
 2. Далее  contains():
    Проверка существования в дереве полного слова.
 3. startsWith():
    Проверка существования пути  по заданному префиксу.
 4. Тест  getByPrefix():
    Собирает и выводит все слова из дерева, которые начинаются с нужного префикса.
    Поиск всех подходящих слов с помощью DFS.
 5. Включение интерактивного режима.
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Trie trie = new Trie();

        System.out.println("Добавление слов в дерево");
        System.out.println("-------------------------");

        String[] words = {
                "tea", "team", "teaching",
                "milk", "mint", "mirror",
                "phone", "photo",
                "book", "boot"
        };

        for (String w : words) {
            trie.insert(w);
            System.out.println("Добавлено слово: " + w);
        }

        System.out.println();
        System.out.println("  Поиск целого слова");
        System.out.println("-------------------------");
        checkContains(trie, "tea");
        checkContains(trie, "teach");   // не полное слово
        checkContains(trie, "phone");
        checkContains(trie, "pho");     // только префикс
        checkContains(trie, "table");   // нет

        System.out.println();
        System.out.println("Проверка наличия префикса");
        System.out.println("-------------------------");
        checkPrefix(trie, "tea");
        checkPrefix(trie, "pho");
        checkPrefix(trie, "m");
        checkPrefix(trie, "z"); // нет

        System.out.println();
        System.out.println("   Слова по префиксу");
        System.out.println("-------------------------");
        printByPrefix(trie, "tea");
        printByPrefix(trie, "ph");
        printByPrefix(trie, "bo");
        printByPrefix(trie, "xyz");     // нет
        printByPrefix(trie, "");        // все слова

        System.out.println();
        System.out.println("  Проверка завершена");
        System.out.println("-------------------------");
        System.out.println();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Хотите запустить интерактивный режим? (да/нет): ");
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("нет")) {
                System.out.println("Работа программы завершена.");
                return;
            } else if (answer.equals("да")) {
                break;
            } else {
                System.out.println("Пожалуйста, введите \"да\" или \"нет\".");
            }
        }

        System.out.println();
        System.out.println("Открыт интерактивный режим!");
        System.out.println();

        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Выберите пункт меню: ");

            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("Введите число от 0 до 4.\n");
                continue;
            }

            int choice;
            try {
                choice = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Некорректный ввод. Ожидалось число от 0 до 4.\n");
                continue;
            }

            System.out.println();

            switch (choice) {
                case 0:
                    System.out.println("Завершение работы программы.");
                    running = false;
                    break;

                case 1:
                    System.out.print("Введите слово для добавления: ");
                    String wordToAdd = scanner.nextLine().trim();
                    try {
                        trie.insert(wordToAdd);
                        System.out.println("Слово \"" + wordToAdd + "\" добавлено в дерево.\n");
                    } catch (IllegalArgumentException ex) {
                        System.out.println("Ошибка: " + ex.getMessage() + "\n");
                    }
                    break;

                case 2:
                    System.out.print("Введите слово для проверки: ");
                    String wordToCheck = scanner.nextLine().trim();
                    try {
                        boolean ok = trie.contains(wordToCheck);
                        System.out.println("contains(\"" + wordToCheck + "\") -> " + ok + "\n");
                    } catch (IllegalArgumentException ex) {
                        System.out.println("Ошибка: " + ex.getMessage() + "\n");
                    }
                    break;

                case 3:
                    System.out.print("Введите префикс для проверки: ");
                    String prefixToCheck = scanner.nextLine().trim();
                    try {
                        boolean ok = trie.startsWith(prefixToCheck);
                        System.out.println("startsWith(\"" + prefixToCheck + "\") -> " + ok + "\n");
                    } catch (IllegalArgumentException ex) {
                        System.out.println("Ошибка: " + ex.getMessage() + "\n");
                    }
                    break;

                case 4:
                    System.out.print("Введите префикс для поиска слов: ");
                    String prefixToSearch = scanner.nextLine().trim();
                    try {
                        System.out.println("getByPrefix(\"" + prefixToSearch + "\") -> " + trie.getByPrefix(prefixToSearch) + "\n");
                    } catch (IllegalArgumentException ex) {
                        System.out.println("Ошибка: " + ex.getMessage() + "\n");
                    }
                    break;

                default:
                    System.out.println("Пункта с таким номером нет. Введите число от 0 до 4.\n");
                    break;
            }
        }

        scanner.close();
    }

    private static void checkContains(Trie trie, String word) {
        boolean ok = trie.contains(word);
        System.out.println("contains(\"" + word + "\") -> " + ok);
    }

    private static void checkPrefix(Trie trie, String prefix) {
        boolean ok = trie.startsWith(prefix);
        System.out.println("startsWith(\"" + prefix + "\") -> " + ok);
    }

    private static void printByPrefix(Trie trie, String prefix) {
        System.out.println("getByPrefix(\"" + prefix + "\") -> " + trie.getByPrefix(prefix));
    }

    private static void printMenu() {
        System.out.println("Меню:");
        System.out.println("0 - выйти");
        System.out.println("1 - добавить слово");
        System.out.println("2 - проверить слово");
        System.out.println("3 - проверить префикс");
        System.out.println("4 - получить слова по префиксу");
    }
}