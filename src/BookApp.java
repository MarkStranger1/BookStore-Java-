import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class BookApp extends JFrame {

    private ArrayList<BookInterface> books = new ArrayList<>();
    private JPanel mainPanel;

    public BookApp() {
        setTitle("Библиотека");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Создание меню
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Файл");
        JMenuItem autoFillItem = new JMenuItem("Автоматическое заполнение");
        JMenuItem loadByteItem = new JMenuItem("Загрузить из байтового потока");
        JMenuItem loadTextItem = new JMenuItem("Загрузить из текстового потока");
        JMenuItem loadFormattedItem = new JMenuItem("Загрузить из форматного текстового потока");

        // Подключение функционала кнопкам
        autoFillItem.addActionListener(e -> autoFill());
        loadByteItem.addActionListener(e -> loadFromByteStream());
        loadTextItem.addActionListener(e -> loadFromTextStream());
        loadFormattedItem.addActionListener(e -> loadFromFormattedTextStream());

        menu.add(autoFillItem);
        menu.add(loadByteItem);
        menu.add(loadTextItem);
        menu.add(loadFormattedItem);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        // Создание возможности для смены отображения
        JMenu settingsMenu = new JMenu("Вид");
        JMenuItem changeStyleMenuItem = new JMenuItem("Поменять внешний вид");
        settingsMenu.add(changeStyleMenuItem);
        menuBar.add(settingsMenu);
        changeStyleMenuItem.addActionListener(e -> showLookAndFeelDialog());

        // Основная панель с прокруткой
        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(mainPanel);
        add(scrollPane);
    }

    private void showLookAndFeelDialog() {
        // Создание диалогового окна для выбора PLaF
        String[] lookAndFeels = {"Metal", "Nimbus", "CDE/Motif", "Windows", "Windows Classic"};
        ButtonGroup group = new ButtonGroup();
        JDialog dialog = new JDialog(this, "Поменять внешний вид", true);
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        for (String laf : lookAndFeels) {
            JRadioButton radioButton = new JRadioButton(laf);
            radioButton.setActionCommand(laf);
            group.add(radioButton);
            panel.add(radioButton);
            radioButton.addActionListener(e -> changeLookAndFeel(laf));
        }

        dialog.add(panel);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void changeLookAndFeel(String laf) {
        try {
            switch (laf) {
                case "Metal":
                    UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
                    break;
                case "Nimbus":
                    UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
                    break;
                case "CDE/Motif":
                    UIManager.setLookAndFeel("com.sun.java.swing.plaf.motif.MotifLookAndFeel");
                    break;
                case "Windows":
                    UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
                    break;
                case "Windows Classic":
                    UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsClassicLookAndFeel");
                    break;
            }
            SwingUtilities.updateComponentTreeUI(this); // Обновляем интерфейс
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void autoFill() {
        // Заполнение массива книг автоматически
        books.clear();
        books.add(new Book("Садоводство для начинающих", 2021, new int[]{120, 150, 300}));
        books.add(new Magazine("Огородник", 2022, new int[]{80, 100, 120,150}));
        books.add(new Magazine("Сад и огород", 2022, new int[]{120, 140, 160, 300}));
        books.add(new Book("Тайны успешного огорода", 2020, new int[]{200, 250}));
        books.add(new Magazine("Секреты урожая", 2023, new int[]{90, 110}));
        books.add(new Magazine("Зеленый мир", 2022, new int[]{70, 90, 110}));
        books.add(new Book("Как вырастить овощи", 2020, new int[]{150, 180}));
        books.add(new Book("Огород без хлопот", 2019, new int[]{130, 160, 300}));
        books.add(new Magazine("Растим вместе", 2021, new int[]{100, 130, 400, 250}));
        books.add(new Book("Органическое земледелие", 2023, new int[]{140, 170}));
        displayBooks();
    }

    private void loadFromByteStream() {
        // Чтение из байтового потока
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("library_byte.dat"))) {
            books.clear();
            while (true) {
                try {
                    // Предполагаем, что в байтовом потоке записаны объекты Book или Magazine
                    BookInterface book = (BookInterface) ois.readObject();
                    books.add(book);
                } catch (EOFException e) {
                    break; // Конец файла
                }
            }
            displayBooks();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void loadFromTextStream() {
        File file = new File("library_text.txt");
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            books.clear();
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(" ");
                String title = parts[0];
                int year = Integer.parseInt(parts[1]);
                // Считываем страницы, начиная с индекса 2
                ArrayList<Integer> pagesList = new ArrayList<>();
                for (int i = 2; i < parts.length; i++) {
                    pagesList.add(Integer.parseInt(parts[i]));
                }
                // Преобразуем список в массив
                int[] pages = pagesList.stream().mapToInt(i -> i).toArray();
                books.add(new Book(title, year, pages));
            }
            displayBooks();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadFromFormattedTextStream() {
        File file = new File("library_formatted.txt");
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            books.clear();
            String line;
            while ((line = br.readLine()) != null) {
                // Извлекаем данные с помощью регулярных выражений
                String title = line.replaceAll(".*Title: (.*), Year: (\\d+), Pages: (.*)", "$1");
                int year = Integer.parseInt(line.replaceAll(".*Year: (\\d+), Pages: (.*)", "$1"));
                String pagesPart = line.replaceAll(".*Pages: (.*)", "$1");
                String[] pagesArray = pagesPart.split(", ");
                // Преобразуем строки в массив целых чисел
                int[] pages = new int[pagesArray.length];
                for (int i = 0; i < pagesArray.length; i++) {
                    pages[i] = Integer.parseInt(pagesArray[i]);
                }
                books.add(new Book(title, year, pages));
            }
            displayBooks();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void displayBooks() {
        mainPanel.removeAll();
        for (int i = 0; i < books.size(); i++) {
            final int index = i; // Создаем финальную переменную для использования в анонимном классе
            BookInterface book = books.get(i);
            JPanel bookPanel = new JPanel();
            bookPanel.setBorder(BorderFactory.createTitledBorder(book.getTitle()));
            bookPanel.add(new JLabel("Год издания: " + book.getYear()));
            bookPanel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    JOptionPane.showMessageDialog(BookApp.this,
                            "Объект №" + (index + 1) + ": \n" + book.toString(),
                            "Детали объекта",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            });
            mainPanel.add(bookPanel);
        }
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BookApp app = new BookApp();
            app.setVisible(true);
        });
    }
}