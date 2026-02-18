import java.io.OutputStream;
import java.io.Writer;

public interface BookInterface {

    String getTitle();
    void setTitle(String title);

    int getYear();
    void setYear(int year);

    int[] getPages();
    void setPages(int[] pages);

    // Запись в байтовый поток
    void output(OutputStream out);

    // Запись в символьный поток
    void write(Writer out);
}