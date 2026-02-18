import java.io.OutputStream;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import java.io.Serializable;

public class Magazine implements BookInterface, Serializable {

    // Рекомендуется для сериализуемых классов
    private static final long serialVersionUID = 1L;

    private String title; // Название журнала
    private int year; // Год выпуска журнала
    private int[] articlesPerPage; // Количество слов в каждой из статей

    // Конструктор по умолчанию
    public Magazine() {
        this.title = "Untitled";
        this.year = 0;
        this.articlesPerPage = new int[0];
    }

    // Конструктор с параметрами
    public Magazine(String title, int year, int[] articlesPerPage) {
        this.title = title;
        this.year = year;
        this.articlesPerPage = articlesPerPage;
    }

    // Метод чтения названия журнала
    @Override
    public String getTitle() {
        return title;
    }

    // Метод изменения названия журнала
    @Override
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new InvalidInputException("Название журнала не может быть пустым.");
        }
        this.title = title;
    }

    // Метод чтения года выпуска журнала
    @Override
    public int getYear() {
        return year;
    }

    // Метод изменения года выпуска журнала
    @Override
    public void setYear(int year) {
        if (year <= 0) {
            throw new InvalidInputException("Год выпуска должен быть положительным.");
        }
        this.year = year;
    }

    // Метод чтения статей журнала
    @Override
    public int[] getPages() {
        return articlesPerPage;
    }

    // Метод изменения статей журнала
    @Override
    public void setPages(int[] articlesPerPage) {
        if (articlesPerPage == null || articlesPerPage.length == 0) {
            throw new InvalidInputException("Массив статей не может быть пустым.");
        }
        for (int articles : articlesPerPage) {
            if (articles <= 0) {
                throw new InvalidInputException("Количество слов в статье должно быть положительным.");
            }
        }
        this.articlesPerPage = articlesPerPage;
    }

    public int getCountArticlesPerPage() {
        return articlesPerPage.length;
    }

    // Переопределение методов Object
    @Override
    public String toString() {
        return "Журнал: \n" +
                "Название: " + title + '\n' +
                "Год выпуска: " + year + '\n' +
                "Количество статей: " + getCountArticlesPerPage() + '\n' +
                "Количество слов на каждой странице: " + Arrays.toString(articlesPerPage);
    }

    // Переопределение равенства двух журналов
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Magazine magazine = (Magazine) o;
        return year == magazine.year && title.equals(magazine.title) && Arrays.equals(articlesPerPage, magazine.articlesPerPage);
    }

    // Переопределение получения хеш-кода журнала
    @Override
    public int hashCode() {
        int result = title.hashCode();
        result = 31 * result + year;
        result = 31 * result + Arrays.hashCode(articlesPerPage);
        return result;
    }

    // Запись в байтовый поток
    @Override
    public void output(OutputStream out) {
        try {
            out.write((title + "\n").getBytes());
            out.write((year + "\n").getBytes());
            out.write((Arrays.toString(articlesPerPage) + "\n").getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Запись в символьный поток
    @Override
    public void write(Writer out) {
        try {
            out.write(title + " " + year + " " + Arrays.toString(articlesPerPage).replaceAll("[\\[\\],]", "") + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}