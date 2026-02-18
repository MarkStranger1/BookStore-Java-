import java.io.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Инициализация байтового потока
        ArrayList<BookInterface> books = new ArrayList<>();
        books.add(new Book("Эффективное_Java", 2018, new int[]{150, 200, 250}));
        books.add(new Book("Чистый_код", 2019, new int[]{180, 220}));
        books.add(new Magazine("Наука_и_жизнь", 2022, new int[]{100, 120, 140}));
        books.add(new Book("Java_для_начинающих", 2017, new int[]{120, 160}));
        books.add(new Magazine("Обзор_гаджетов", 2023, new int[]{300, 350}));
        books.add(new Magazine("Природа", 2021, new int[]{200, 200, 250}));
        books.add(new Book("Параллельное_программирование_на_Java", 2020, new int[]{130, 170}));
        books.add(new Magazine("Технические_инновации", 2022, new int[]{400, 450}));
        books.add(new Magazine("Программирование_сегодня", 2023, new int[]{250, 300}));
        books.add(new Book("Шаблоны_проектирования", 2016, new int[]{140, 180}));

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("library_byte.dat"))) {
            for (BookInterface book : books) {
                oos.writeObject(book); // Сериализация объекта
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}