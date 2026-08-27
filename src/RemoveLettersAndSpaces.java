import java.util.Scanner;

public class RemoveLettersAndSpaces {
    public static void main(String[] args) {
        // Создаем объект Scanner для ввода данных
        Scanner scanner = new Scanner(System.in);

        // Запрашиваем у пользователя ввод текста
        System.out.println("Введите текст:");
        String inputText = scanner.nextLine();

        // Удаляем все буквы (латиница, кириллица) и пробелы
        // Регулярное выражение: [a-zA-Zа-яА-Я\\s]
        // [a-zA-Z] - все латинские буквы
        // [а-яА-Я] - все русские буквы
        // \\s - все пробельные символы
        String result = inputText.replaceAll("[a-zA-Zа-яА-Я\\s]", "");

        // Выводим обработанный текст
        System.out.println("Результат:");
        System.out.println(result);

        // Закрываем Scanner
        scanner.close();
    }
}
