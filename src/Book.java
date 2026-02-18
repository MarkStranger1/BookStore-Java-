import java.io.OutputStream;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import java.io.Serializable;

public class Book implements BookInterface, Serializable {

    private String title; // Название книги
    private int year; // Год издание книги
    private int[] pages; // Количество слов на каждой странице

    // Конструктор по умолчанию
    public Book() {
        this.title = "Unknown";
        this.year = 0;
        this.pages = new int[0];
    }

    // Конструктор с параметрами
    public Book(String title, int year, int[] pages) {
        this.title = title;
        this.year = year;
        this.pages = pages;
    }

    // Метод чтения названию книги
    @Override
    public String getTitle() {
        return title;
    }

    // Метод изменения названия книги
    @Override
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new InvalidInputException("Название книги не может быть пустым.");
        }
        this.title = title;
    }

    // Метод чтения года издания книги
    @Override
    public int getYear() {
        return year;
    }

    // Метод изменения года издания книги
    @Override
    public void setYear(int year) {
        if (year <= 0) {
            throw new InvalidInputException("Год издания должен быть положительным.");
        }
        this.year = year;
    }

    // Метод чтения страниц книги
    @Override
    public int[] getPages() {
        return pages;
    }

    // Метод изменения страниц книги
    @Override
    public void setPages(int[] pages) {
        if (pages == null || pages.length == 0) {
            throw new InvalidInputException("Массив страниц не может быть пустым.");
        }
        for (int page : pages) {
            if (page <= 0) {
                throw new InvalidInputException("Количество слов на каждой странице должно быть положительным.");
            }
        }
        this.pages = pages;
    }

    public int getCountPages() {
        return pages.length;
    }

    // Переопределение методов Object
    @Override
    public String toString() {
        return "Книга: \n" +
                "Название: " + title + '\n' +
                "Год выпуска: " + year + '\n' +
                "Количество страниц: " + getCountPages() + '\n' +
                "Количество слов на каждой странице: " + Arrays.toString(pages);
    }

    // Переопределения равенства двух книг
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return year == book.year && title.equals(book.title) && Arrays.equals(pages, book.pages);
    }

    // Переопределение получения хеш-кода книги
    @Override
    public int hashCode() {
        int result = title.hashCode();
        result = 31 * result + year;
        result = 31 * result + Arrays.hashCode(pages);
        return result;
    }

    // Запись в байтовый поток
    @Override
    public void output(OutputStream out) {
        try {
            out.write((title + "\n").getBytes());
            out.write((year + "\n").getBytes());
            out.write((Arrays.toString(pages) + "\n").getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Запись в символьный поток
    @Override
    public void write(Writer out) {
        try {
            out.write(title + " " + year + " " + Arrays.toString(pages).replaceAll("[\\[\\],]", "") + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}